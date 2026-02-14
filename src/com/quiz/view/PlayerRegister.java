package com.quiz.view;

import com.quiz.dao.UserDAO;
import com.quiz.model.User;
import com.quiz.ui.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class PlayerRegister extends JFrame {
    
    private static final long serialVersionUID = 1L; 

    private JPanel contentPane;
    private JTextField txtName, txtAge, txtUser;
    private JPasswordField txtPass, txtConfirmPass;
    private JComboBox<String> comboLevel;

    public PlayerRegister() {
        setTitle("Player Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 550);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);
        Theme.apply(this);

        JLabel lblTitle = new JLabel("Register New Player");
        lblTitle.setBounds(0, 20, 450, 30);
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        Theme.styleTitle(lblTitle);
        contentPane.add(lblTitle);

        addField("Full Name:", 70, txtName = new JTextField());
        addField("Age:", 120, txtAge = new JTextField());
        addField("Username:", 170, txtUser = new JTextField());

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(50, 220, 100, 20);
        Theme.styleLabel(lblPass);
        contentPane.add(lblPass);

        txtPass = new JPasswordField();
        txtPass.setBounds(150, 220, 230, 30);
        Theme.styleTextField(txtPass);
        contentPane.add(txtPass);

        JLabel lblConfirm = new JLabel("Confirm Pass:");
        lblConfirm.setBounds(50, 270, 100, 20);
        Theme.styleLabel(lblConfirm);
        contentPane.add(lblConfirm);

        txtConfirmPass = new JPasswordField();
        txtConfirmPass.setBounds(150, 270, 230, 30);
        Theme.styleTextField(txtConfirmPass);
        contentPane.add(txtConfirmPass);

        JLabel lblLevel = new JLabel("Level:");
        lblLevel.setBounds(50, 320, 100, 20);
        Theme.styleLabel(lblLevel);
        contentPane.add(lblLevel);

        String[] levels = { "Beginner", "Intermediate", "Advanced" };
        comboLevel = new JComboBox<>(levels);
        comboLevel.setBounds(150, 320, 230, 30);
        contentPane.add(comboLevel);

        JButton btnRegister = new JButton("Register & Login");
        btnRegister.setBounds(100, 380, 250, 40);
        Theme.styleButton(btnRegister);
        btnRegister.addActionListener(e -> handleRegistration());
        contentPane.add(btnRegister);

        JButton btnLogin = new JButton("Already have an account? Login");
        btnLogin.setBounds(50, 440, 350, 20);
        btnLogin.setBorder(null);
        btnLogin.setBackground(Color.WHITE);
        btnLogin.setForeground(Color.BLACK);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.addActionListener(e -> {
            dispose();
            new com.quiz.ui.LoginFrame().setVisible(true);
        });
        contentPane.add(btnLogin);
    }

    private void addField(String label, int y, JTextField field) {
        JLabel lbl = new JLabel(label);
        lbl.setBounds(50, y, 100, 20);
        Theme.styleLabel(lbl);
        contentPane.add(lbl);
        field.setBounds(150, y, 230, 30);
        Theme.styleTextField(field);
        contentPane.add(field);
    }

    private void handleRegistration() {
        String username = txtUser.getText();
        String password = new String(txtPass.getPassword());
        String confirmPassword = new String(txtConfirmPass.getPassword()); // Get confirm pass
        String ageStr = txtAge.getText();
        String level = comboLevel.getSelectedItem().toString();

        if (username.isEmpty() || password.isEmpty() || ageStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter all details!");
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!", "Registration Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int age = Integer.parseInt(ageStr);
            User newUser = new User(username, password, "PLAYER", age, level);
            UserDAO dao = new UserDAO();

            if (dao.registerUser(newUser)) {
                JOptionPane.showMessageDialog(this, "Registration Successful!");
                User u = dao.loginUser(username, password);
                dispose();
                new UserDashboard(u).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Registration Failed (Username might be taken).", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age must be a number!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}