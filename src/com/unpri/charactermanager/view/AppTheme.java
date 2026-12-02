package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterType;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

public final class AppTheme {

    public static final int HIGH_LEVEL_THRESHOLD = 5;

    public static final Color BG_MAIN    = Color.decode("#13131f");
    public static final Color TEXT_MAIN  = Color.decode("#dfe6e9");
    public static final Color TEXT_LIGHT = Color.WHITE;
    public static final Color GOLD       = Color.decode("#fdcb6e");

    public static final Font FONT_TITLE = new Font("SansSerif", Font.BOLD, 22);
    public static final Font FONT_BODY  = new Font("SansSerif", Font.PLAIN, 14);
    public static final Font FONT_MONO  = new Font("Monospaced", Font.PLAIN, 13);

    public static final Border CARD_BORDER = 
            BorderFactory.createEmptyBorder(8, 12, 8, 12);

    public static final Border BORDER_WARRIOR = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.decode("#ff7675"), 2), CARD_BORDER);
    public static final Border BORDER_MAGE = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.decode("#74b9ff"), 2), CARD_BORDER);
    public static final Border BORDER_ARCHER = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.decode("#55efc4"), 2), CARD_BORDER);
    public static final Border BORDER_HEALER = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.decode("#a29bfe"), 2), CARD_BORDER);

    private AppTheme() { }

    public static Color colorFor(CharacterType type) {
        return switch (type) {
            case WARRIOR -> Color.decode("#d63031");
            case MAGE -> Color.decode("#0984e3");
            case ARCHER -> Color.decode("#00b894");
            case HEALER -> Color.decode("#6c5ce7");
            default -> Color.GRAY;
        };
    }

    public static Border borderFor(CharacterType type) {
        return switch (type) {
            case WARRIOR -> BORDER_WARRIOR;
            case MAGE -> BORDER_MAGE;
            case ARCHER -> BORDER_ARCHER;
            case HEALER -> BORDER_HEALER;
            default -> CARD_BORDER;
        };
    }

    public static String describe(CharacterType type) {
        return switch (type) {
            case WARRIOR -> "Warrior: Jarak dekat, HP tinggi, pertahanan kuat.";
            case MAGE -> "Mage: Serangan sihir area, HP rendah, burst damage.";
            case ARCHER -> "Archer: Jarak jauh, kecepatan tinggi, serangan seimbang.";
            case HEALER -> "Healer: Mendukung tim dengan pemulihan.";
            default -> "Role belum terdaftar";
        };
    }
}