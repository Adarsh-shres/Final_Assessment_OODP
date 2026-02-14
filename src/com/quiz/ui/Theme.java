package com.quiz.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class Theme {
    public static final Color BACKGROUND = Color.WHITE;
    public static final Color FOREGROUND = Color.BLACK;
    public static final Color ACCENT = Color.BLACK;
    public static final Color TEXT_COLOR = Color.BLACK;
    public static final Color BUTTON_BG = Color.BLACK;
    public static final Color BUTTON_FG = Color.WHITE;
    public static final Color BUTTON_HOVER = Color.DARK_GRAY;

    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font FONT_REGULAR = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_BOLD = new Font("Segoe UI", Font.BOLD, 14);

    public static void apply(JFrame frame) {
        frame.getContentPane().setBackground(BACKGROUND);
    }

    public static void styleButton(JButton btn) {
        btn.setBackground(BUTTON_BG);
        btn.setForeground(BUTTON_FG);
        btn.setFont(FONT_BOLD);
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void styleTextField(JTextField tf) {
        tf.setBackground(BACKGROUND);
        tf.setForeground(TEXT_COLOR);
        tf.setFont(FONT_REGULAR);
        tf.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(ACCENT, 1),
                new EmptyBorder(5, 5, 5, 5)));
    }

    public static void styleLabel(JLabel lbl) {
        lbl.setForeground(TEXT_COLOR);
        lbl.setFont(FONT_REGULAR);
    }

    public static void styleTitle(JLabel lbl) {
        lbl.setForeground(TEXT_COLOR);
        lbl.setFont(FONT_TITLE);
    }
}
