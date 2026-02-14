package com.quiz.ui;

import java.awt.EventQueue;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.quiz.dao.UserDAO;
import com.quiz.model.User;

public class LoginFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField usernameField;
	private JTextField passwordField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LoginFrame frame = new LoginFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public LoginFrame() {
		setTitle("Quiz App Login");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 400, 350);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		Theme.apply(this);

		JLabel lblTitle = new JLabel("Login");
		lblTitle.setBounds(0, 30, 400, 40);
		lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
		Theme.styleTitle(lblTitle);
		contentPane.add(lblTitle);

		JLabel lblUser = new JLabel("Username:");
		lblUser.setBounds(50, 90, 100, 20);
		Theme.styleLabel(lblUser);
		contentPane.add(lblUser);

		usernameField = new JTextField();
		usernameField.setBounds(50, 115, 280, 30);
		Theme.styleTextField(usernameField);
		contentPane.add(usernameField);

		JLabel lblPass = new JLabel("Password:");
		lblPass.setBounds(50, 155, 100, 20);
		Theme.styleLabel(lblPass);
		contentPane.add(lblPass);

		passwordField = new JPasswordField();
		passwordField.setBounds(50, 180, 280, 30);
		Theme.styleTextField(passwordField); // Works for JPasswordField too as it extends JTextField
		contentPane.add(passwordField);

		JButton btnLogin = new JButton("Login");
		btnLogin.setBounds(50, 230, 280, 40);
		Theme.styleButton(btnLogin);
		btnLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String user = usernameField.getText();
				String pass = new String(((JPasswordField) passwordField).getPassword()); // Safe cast

				UserDAO dao = new UserDAO();
				User u = dao.loginUser(user, pass);

				if (u != null) {
					dispose();
					if ("ADMIN".equalsIgnoreCase(u.getRole())) {
						new com.quiz.view.AdminPanel().setVisible(true);
					} else {
						new com.quiz.view.UserDashboard(u).setVisible(true);
					}
				} else {
					JOptionPane.showMessageDialog(LoginFrame.this, "Invalid credentials!", "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		contentPane.add(btnLogin);

		JButton btnRegister = new JButton("Register New Account");
		btnRegister.setBounds(50, 280, 280, 20);
		btnRegister.setBorder(null);
		btnRegister.setBackground(Color.WHITE);
		btnRegister.setForeground(Color.BLACK);
		btnRegister.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnRegister.addActionListener(e -> {
			dispose();
			new com.quiz.view.PlayerRegister().setVisible(true);
		});
		contentPane.add(btnRegister);

	}
}
