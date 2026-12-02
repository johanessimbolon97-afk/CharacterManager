package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterType;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

public final class AppTheme {

    public static final int HIGH_LEVEL_THRESHOLD = 5;

    public static final Color BG_MAIN = new Color(24, 27, 34);
    public static final Color TEXT_MAIN = new Color(185, 194, 210);
    public static final Color TEXT_LIGHT = new Color(242, 245, 250);
    public static final Color GOLD = new Color(235, 185, 65);

    public static final Color ERROR_RED = new Color(220, 68, 68);
    public static final Color SUCCESS_GREEN = new Color(46, 160, 67);

    public static final Font FONT_TITLE = new Font("SansSerif", Font.BOLD, 18);
    public static final Font FONT_BODY = new Font("SansSerif", Font.BOLD, 13);
    public static final Font FONT_MONO = new Font("Monospaced", Font.PLAIN, 12);

    public static final Border CARD_BORDER = BorderFactory.createEmptyBorder(8, 10, 8, 10);

    public static final Border INPUT_BORDER_DEFAULT = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(TEXT_MAIN, 1),
            BorderFactory.createEmptyBorder(4, 6, 4, 6)
    );

    public static final Border INPUT_BORDER_ERROR = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ERROR_RED, 2),
            BorderFactory.createEmptyBorder(4, 6, 4, 6)
    );

    private AppTheme() {
    }

    public static Color colorFor(CharacterType type) {
        if (type == null) {
            return TEXT_LIGHT;
        }
        return switch (type) {
            case WARRIOR -> new Color(225, 85, 85);
            case MAGE -> new Color(115, 155, 255);
            case ARCHER -> new Color(80, 195, 125);
            case HEALER -> new Color(235, 185, 65);
        };
    }

    public static Border borderFor(CharacterType type) {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(colorFor(type), 2),
                CARD_BORDER
        );
    }

    public static String describe(CharacterType type) {
        if (type == null) {
            return "Peran tidak diketahui";
        }
        return switch (type) {
            case WARRIOR -> "Petarung jarak dekat dengan pertahanan tinggi.";
            case MAGE -> "Pengguna sihir kuat (batas level maks 60).";
            case ARCHER -> "Penyerang jarak jauh dengan akurasi tinggi.";
            case HEALER -> "Pendukung pemulihan HP dan tim.";
        };
    }
}