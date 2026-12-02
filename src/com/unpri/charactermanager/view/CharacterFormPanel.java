package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.text.ParseException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

public class CharacterFormPanel extends JPanel {

    private final CharacterManager manager;
    private final Runnable onCharacterAdded;

    private final JTextField nameField;
    private final JComboBox<CharacterType> typeComboBox;
    private final JSpinner levelSpinner;
    private final JButton submitButton;
    private final JLabel feedbackLabel;

    public CharacterFormPanel(CharacterManager manager, Runnable onCharacterAdded) {
        this.manager = manager;
        this.onCharacterAdded = onCharacterAdded;

        this.nameField = new JTextField(16);
        this.typeComboBox = new JComboBox<>(CharacterType.values());
        this.levelSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 99, 1));
        this.submitButton = new JButton("+ Tambah Karakter");
        this.feedbackLabel = new JLabel(" ");

        initLayout();
        initListeners();
    }

    private void initLayout() {
        setLayout(new BorderLayout(8, 6));
        setBackground(AppTheme.BG_MAIN);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AppTheme.TEXT_MAIN, 1),
                AppTheme.CARD_BORDER
        ));

        JPanel formGrid = new JPanel(new GridBagLayout());
        formGrid.setBackground(AppTheme.BG_MAIN);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 6, 4, 6);
        gbc.anchor = GridBagConstraints.WEST;

        nameField.setFont(AppTheme.FONT_MONO);
        nameField.setBackground(AppTheme.BG_MAIN);
        nameField.setForeground(AppTheme.TEXT_LIGHT);
        nameField.setCaretColor(AppTheme.GOLD);
        nameField.setBorder(AppTheme.INPUT_BORDER_DEFAULT);

        typeComboBox.setFont(AppTheme.FONT_MONO);
        typeComboBox.setBackground(AppTheme.BG_MAIN);
        typeComboBox.setForeground(AppTheme.TEXT_LIGHT);

        levelSpinner.setFont(AppTheme.FONT_MONO);
        ((JSpinner.DefaultEditor) levelSpinner.getEditor()).getTextField().setForeground(AppTheme.TEXT_LIGHT);
        ((JSpinner.DefaultEditor) levelSpinner.getEditor()).getTextField().setBackground(AppTheme.BG_MAIN);

        submitButton.setFont(AppTheme.FONT_BODY);
        submitButton.setBackground(AppTheme.GOLD);
        submitButton.setForeground(AppTheme.BG_MAIN);
        submitButton.setFocusPainted(false);

        JLabel nameLbl = createFieldLabel("Nama:");
        JLabel typeLbl = createFieldLabel("Role:");
        JLabel levelLbl = createFieldLabel("Level:");

        gbc.gridx = 0; gbc.gridy = 0; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        formGrid.add(nameLbl, gbc);

        gbc.gridx = 1; gbc.gridy = 0; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formGrid.add(nameField, gbc);

        gbc.gridx = 2; gbc.gridy = 0; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        formGrid.add(typeLbl, gbc);

        gbc.gridx = 3; gbc.gridy = 0; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        formGrid.add(typeComboBox, gbc);

        gbc.gridx = 4; gbc.gridy = 0; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        formGrid.add(levelLbl, gbc);

        gbc.gridx = 5; gbc.gridy = 0; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        formGrid.add(levelSpinner, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        buttonPanel.setBackground(AppTheme.BG_MAIN);
        buttonPanel.add(submitButton);

        gbc.gridx = 6; gbc.gridy = 0; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        formGrid.add(buttonPanel, gbc);

        feedbackLabel.setFont(AppTheme.FONT_MONO);
        feedbackLabel.setForeground(AppTheme.TEXT_MAIN);

        add(formGrid, BorderLayout.CENTER);
        add(feedbackLabel, BorderLayout.SOUTH);
    }

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(AppTheme.FONT_BODY);
        label.setForeground(AppTheme.TEXT_LIGHT);
        return label;
    }

    private void initListeners() {
        submitButton.addActionListener(e -> handleSubmit());
        nameField.addActionListener(e -> handleSubmit());
    }

    private void handleSubmit() {
        resetFieldStyles();

        String rawName = nameField.getText();
        String nameError = validateName(rawName);
        if (nameError != null) {
            showError(nameError, true);
            return;
        }

        String cleanName = rawName.trim().replaceAll("\\s+", " ");
        CharacterType selectedType = (CharacterType) typeComboBox.getSelectedItem();

        int level;
        try {
            levelSpinner.commitEdit();
            level = (Integer) levelSpinner.getValue();
        } catch (ParseException ex) {
            showError("Level harus berupa angka valid (1-99).", false);
            return;
        }

        if (level < 1 || level > 99) {
            showError("Level harus berada di rentang 1 sampai 99.", false);
            return;
        }

        try {
            int id = manager.getNextId();
            int hp = 90 + (level * 12);
            int atk = 15 + (level * 4);
            int mana = 50;

            Character newCharacter = new Character(id, cleanName, selectedType, level, hp, atk, mana);
            manager.addCharacter(newCharacter);

            nameField.setText("");
            levelSpinner.setValue(1);
            typeComboBox.setSelectedIndex(0);

            feedbackLabel.setForeground(AppTheme.SUCCESS_GREEN);
            feedbackLabel.setText("Karakter \"" + cleanName + "\" berhasil ditambahkan.");

            if (onCharacterAdded != null) {
                onCharacterAdded.run();
            }
        } catch (IllegalArgumentException | IllegalStateException ex) {
            showError(ex.getMessage(), false);
        }
    }

    private String validateName(String rawName) {
        if (rawName == null || rawName.trim().isEmpty()) {
            return "Nama karakter tidak boleh kosong.";
        }

        String trimmed = rawName.trim();
        if (trimmed.length() < 2 || trimmed.length() > 20) {
            return "Panjang nama harus antara 2 sampai 20 karakter.";
        }

        if (trimmed.contains("  ") || !trimmed.matches("[A-Za-z0-9 ]+")) {
            return "Nama hanya boleh berisi huruf, angka, dan spasi tunggal.";
        }

        if (manager.isNameTaken(trimmed)) {
            return "Nama karakter \"" + trimmed + "\" sudah terdaftar.";
        }

        return null;
    }

    private void resetFieldStyles() {
        nameField.setBorder(AppTheme.INPUT_BORDER_DEFAULT);
    }

    private void showError(String message, boolean focusName) {
        feedbackLabel.setForeground(AppTheme.ERROR_RED);
        feedbackLabel.setText(message);
        if (focusName) {
            nameField.setBorder(AppTheme.INPUT_BORDER_ERROR);
            nameField.requestFocusInWindow();
        }
    }
}