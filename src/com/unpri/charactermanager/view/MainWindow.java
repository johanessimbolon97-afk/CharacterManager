package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

public class MainWindow extends JFrame {

    private final CharacterManager manager;

    private JPanel northContainer;
    private JPanel statsPanel;
    private JPanel cardsGridPanel;
    private JScrollPane scrollPane;
    private JLabel statusLeftLabel;

    public MainWindow(CharacterManager manager) {
        super("Character Manager v0.6");
        this.manager = manager;

        initComponents();

        pack();
        setMinimumSize(new Dimension(640, 480));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        JPanel rootPanel = new JPanel(new BorderLayout(10, 10));
        rootPanel.setBackground(AppTheme.BG_MAIN);
        rootPanel.setBorder(AppTheme.CARD_BORDER);

        // NORTH: Header + Statistik + Form Input (CharacterFormPanel)
        northContainer = new JPanel();
        northContainer.setLayout(new BoxLayout(northContainer, BoxLayout.Y_AXIS));
        northContainer.setBackground(AppTheme.BG_MAIN);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(AppTheme.BG_MAIN);
        headerPanel.setBorder(AppTheme.CARD_BORDER);
        headerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel titleLabel = new JLabel("CHARACTER MANAGER — ROSTER", SwingConstants.LEFT);
        titleLabel.setFont(AppTheme.FONT_TITLE);
        titleLabel.setForeground(AppTheme.GOLD);
        headerPanel.add(titleLabel, BorderLayout.CENTER);

        statsPanel = buildStatsPanel();
        statsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        CharacterFormPanel formPanel = new CharacterFormPanel(manager, this::refreshList);
        formPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        northContainer.add(headerPanel);
        northContainer.add(Box.createVerticalStrut(6));
        northContainer.add(statsPanel);
        northContainer.add(Box.createVerticalStrut(8));
        northContainer.add(formPanel);

        rootPanel.add(northContainer, BorderLayout.NORTH);

        // CENTER: Grid Kartu di NORTH Panel Pembungkus -> JScrollPane
        cardsGridPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        cardsGridPanel.setBackground(AppTheme.BG_MAIN);

        JPanel listWrapperPanel = new JPanel(new BorderLayout());
        listWrapperPanel.setBackground(AppTheme.BG_MAIN);
        listWrapperPanel.setBorder(AppTheme.CARD_BORDER);
        listWrapperPanel.add(cardsGridPanel, BorderLayout.NORTH);

        scrollPane = new JScrollPane(listWrapperPanel);
        scrollPane.setPreferredSize(new Dimension(560, 360));
        scrollPane.getViewport().setBackground(AppTheme.BG_MAIN);
        scrollPane.setBorder(BorderFactory.createLineBorder(AppTheme.TEXT_MAIN, 1));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        rootPanel.add(scrollPane, BorderLayout.CENTER);

        // EAST: Legenda (BoxLayout Y_AXIS dari CharacterType.values() + Strut + Glue)
        JPanel legendPanel = new JPanel();
        legendPanel.setLayout(new BoxLayout(legendPanel, BoxLayout.Y_AXIS));
        legendPanel.setBackground(AppTheme.BG_MAIN);
        legendPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AppTheme.GOLD, 1),
                AppTheme.CARD_BORDER
        ));

        JLabel legendTitle = new JLabel("LEGENDA ROLE", SwingConstants.CENTER);
        legendTitle.setFont(AppTheme.FONT_BODY);
        legendTitle.setForeground(AppTheme.GOLD);
        legendTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        legendPanel.add(legendTitle);
        legendPanel.add(Box.createVerticalStrut(10));

        for (CharacterType type : CharacterType.values()) {
            JPanel itemRow = new JPanel(new BorderLayout(8, 0));
            itemRow.setBackground(AppTheme.BG_MAIN);
            itemRow.setBorder(AppTheme.borderFor(type));
            itemRow.setMinimumSize(new Dimension(260, 82));
            itemRow.setPreferredSize(new Dimension(270, 85));
            itemRow.setMaximumSize(new Dimension(280, 90));

            JPanel colorBadge = new JPanel();
            colorBadge.setBackground(AppTheme.colorFor(type));
            colorBadge.setPreferredSize(new Dimension(14, 14));

            JLabel roleLabel = new JLabel("<html><b>" + type.name() + "</b><br/>"
                    + AppTheme.describe(type) + "</html>");
            roleLabel.setFont(AppTheme.FONT_MONO);
            roleLabel.setForeground(AppTheme.TEXT_MAIN);

            itemRow.add(colorBadge, BorderLayout.WEST);
            itemRow.add(roleLabel, BorderLayout.CENTER);

            legendPanel.add(itemRow);
            legendPanel.add(Box.createVerticalStrut(8));
        }

        legendPanel.add(Box.createVerticalGlue());
        rootPanel.add(legendPanel, BorderLayout.EAST);

        // SOUTH: Bar Status (Teks di kiri, "v0.6" di kanan)
        JPanel statusBarPanel = new JPanel(new BorderLayout());
        statusBarPanel.setBackground(AppTheme.BG_MAIN);
        statusBarPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, AppTheme.TEXT_MAIN),
                AppTheme.CARD_BORDER
        ));

        statusLeftLabel = new JLabel();
        statusLeftLabel.setFont(AppTheme.FONT_MONO);
        statusLeftLabel.setForeground(AppTheme.TEXT_MAIN);

        JLabel statusRightLabel = new JLabel("v0.6");
        statusRightLabel.setFont(AppTheme.FONT_MONO);
        statusRightLabel.setForeground(AppTheme.GOLD);

        statusBarPanel.add(statusLeftLabel, BorderLayout.WEST);
        statusBarPanel.add(statusRightLabel, BorderLayout.EAST);

        rootPanel.add(statusBarPanel, BorderLayout.SOUTH);

        setContentPane(rootPanel);
        refreshList();
    }

    public void refreshList() {
        List<Character> allCharacters = manager.getAllCharacters();

        cardsGridPanel.removeAll();
        for (Character character : allCharacters) {
            cardsGridPanel.add(createCharacterCard(character));
        }

        JPanel updatedStats = buildStatsPanel();
        updatedStats.setAlignmentX(Component.LEFT_ALIGNMENT);
        int statsIndex = -1;
        for (int i = 0; i < northContainer.getComponentCount(); i++) {
            if (northContainer.getComponent(i) == statsPanel) {
                statsIndex = i;
                break;
            }
        }
        if (statsIndex != -1) {
            northContainer.remove(statsIndex);
            northContainer.add(updatedStats, statsIndex);
            statsPanel = updatedStats;
        }

        statusLeftLabel.setText("Total Karakter: " + allCharacters.size() + " | Form Input Aktif");

        cardsGridPanel.revalidate();
        cardsGridPanel.repaint();
        northContainer.revalidate();
        northContainer.repaint();
        scrollPane.revalidate();
        scrollPane.repaint();
    }

    private JPanel buildStatsPanel() {
        List<Character> list = manager.getAllCharacters();
        int total = list.size();
        int highLevelCount = 0;
        int totalHp = 0;
        int totalAtk = 0;

        for (Character c : list) {
            if (c.getLevel() >= AppTheme.HIGH_LEVEL_THRESHOLD) {
                highLevelCount++;
            }
            totalHp += c.getHitPoints();
            totalAtk += c.getAttackPower();
        }

        JPanel statsGrid = new JPanel(new GridLayout(2, 2, 8, 8));
        statsGrid.setBackground(AppTheme.BG_MAIN);
        statsGrid.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AppTheme.TEXT_MAIN, 1),
                AppTheme.CARD_BORDER
        ));

        statsGrid.add(createStatLabel("Total Karakter: " + total));
        statsGrid.add(createStatLabel("Level >= " + AppTheme.HIGH_LEVEL_THRESHOLD + ": " + highLevelCount));
        statsGrid.add(createStatLabel("Total HP: " + totalHp));
        statsGrid.add(createStatLabel("Total ATK: " + totalAtk));

        return statsGrid;
    }

    private JLabel createStatLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(AppTheme.FONT_MONO);
        label.setForeground(AppTheme.TEXT_LIGHT);
        return label;
    }

    private JPanel createCharacterCard(Character c) {
        JPanel card = new JPanel(new BorderLayout(4, 4));
        card.setBackground(AppTheme.BG_MAIN);
        card.setBorder(AppTheme.borderFor(c.getType()));

        boolean isHighLevel = c.getLevel() >= AppTheme.HIGH_LEVEL_THRESHOLD;
        String badge = isHighLevel ? " ★" : "";

        JLabel nameLabel = new JLabel("#" + c.getId() + " " + c.getName() + badge);
        nameLabel.setFont(isHighLevel
                ? AppTheme.FONT_BODY.deriveFont(java.awt.Font.BOLD)
                : AppTheme.FONT_BODY);
        nameLabel.setForeground(isHighLevel ? AppTheme.GOLD : AppTheme.TEXT_LIGHT);

        JLabel roleLabel = new JLabel(c.getType().name() + " · Lv." + c.getLevel());
        roleLabel.setFont(AppTheme.FONT_MONO);
        roleLabel.setForeground(AppTheme.colorFor(c.getType()));

        JLabel statsLabel = new JLabel(
                "HP: " + c.getHitPoints() + " | ATK: " + c.getAttackPower() + " | Mana: " + c.getMana()
        );
        statsLabel.setFont(AppTheme.FONT_MONO);
        statsLabel.setForeground(AppTheme.TEXT_MAIN);

        String tooltipText = "<html><b>" + c.getName() + "</b> (" + AppTheme.describe(c.getType()) + ")<br>"
                + "Status: HP " + c.getHitPoints() + " | ATK " + c.getAttackPower()
                + " | Mana " + c.getMana() + "</html>";
        card.setToolTipText(tooltipText);
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        if (c.getLevel() == 1) {
            card.setEnabled(false);
        }

        card.add(nameLabel, BorderLayout.NORTH);
        card.add(roleLabel, BorderLayout.CENTER);
        card.add(statsLabel, BorderLayout.SOUTH);

        return card;
    }
}