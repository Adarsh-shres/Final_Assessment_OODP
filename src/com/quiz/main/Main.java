package com.quiz.main;

import com.quiz.database.DatabaseSetup;
import com.quiz.ui.LoginFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        DatabaseSetup.setupDatabase();

        SwingUtilities.invokeLater(() -> {
            try {
                LoginFrame frame = new LoginFrame();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
