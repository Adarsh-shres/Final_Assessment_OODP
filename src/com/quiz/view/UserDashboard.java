package com.quiz.view;

import com.quiz.dao.ResultDAO;
import com.quiz.model.Result;
import com.quiz.model.User;
import com.quiz.ui.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Optional;

public class UserDashboard extends JFrame {

    private static final long serialVersionUID = 1L;

    private User user;
    private JComboBox<String> difficultySelector;

    public UserDashboard(User user) {
        this.user = user;
        setTitle("User Dashboard - " + user.getUsername());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 800, 600);

        JPanel contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null);
        setContentPane(contentPane);
        Theme.apply(this);

        JLabel lblWelcome = new JLabel("Welcome, " + user.getUsername());
        lblWelcome.setBounds(20, 20, 400, 40);
        Theme.styleTitle(lblWelcome);
        contentPane.add(lblWelcome);

        JLabel lblStats = new JLabel("Your Rank: " + user.getCurrentLevel());
        lblStats.setBounds(20, 70, 300, 20);
        Theme.styleLabel(lblStats);
        contentPane.add(lblStats);

        JLabel lblSelect = new JLabel("Select Difficulty:");
        lblSelect.setBounds(20, 110, 120, 25);
        Theme.styleLabel(lblSelect);
        contentPane.add(lblSelect);

        String[] levels = { "Beginner", "Intermediate", "Advanced" };
        difficultySelector = new JComboBox<>(levels);
        difficultySelector.setBounds(150, 110, 150, 25);
        difficultySelector.setSelectedItem(user.getCurrentLevel());
        contentPane.add(difficultySelector);

        
        JButton btnStart = new JButton("Start Quiz");
        btnStart.setBounds(20, 150, 200, 40);
        Theme.styleButton(btnStart);
        btnStart.addActionListener(e -> {
            String chosenLevel = difficultySelector.getSelectedItem().toString();
            new QuizInterface(user, chosenLevel).setVisible(true);
            dispose();
        });
        contentPane.add(btnStart);

        JButton btnLeaderboard = new JButton("Leaderboard");
        btnLeaderboard.setBounds(240, 150, 200, 40);
        Theme.styleButton(btnLeaderboard);
        btnLeaderboard.addActionListener(e -> new StatsBoard().setVisible(true));
        contentPane.add(btnLeaderboard);

        JButton btnSearch = new JButton("Search Player ID");
        btnSearch.setBounds(460, 150, 200, 40);
        Theme.styleButton(btnSearch);
        btnSearch.setBackground(Color.DARK_GRAY);
        btnSearch.addActionListener(e -> searchPlayer());
        contentPane.add(btnSearch);

        JLabel lblHistory = new JLabel("Recent Results:");
        lblHistory.setBounds(20, 210, 200, 30);
        Theme.styleLabel(lblHistory);
        contentPane.add(lblHistory);

        String[] cols = { "Date", "Score", "Total", "Level", "Verdict" };
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, 250, 740, 280);
        contentPane.add(scroll);

        loadResults(model);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBounds(650, 30, 100, 30);
        Theme.styleButton(btnLogout);
        btnLogout.setBackground(Color.WHITE);
        btnLogout.setForeground(Color.BLACK);
        btnLogout.addActionListener(e -> {
            dispose();
            new com.quiz.ui.LoginFrame().setVisible(true);
        });
        contentPane.add(btnLogout);
    }

    private void loadResults(DefaultTableModel model) {
        ResultDAO dao = new ResultDAO();
        List<Result> results = dao.getAllResults();

        for (Result r : results) {
            if (r.getUserId() == user.getId()) {
                double pct = (double) r.getScore() / r.getTotalQuestions();
                String verdict = pct >= 0.5 ? "Passed" : "Failed";
                model.addRow(new Object[] {
                        r.getDateTaken(),
                        r.getScore(),
                        r.getTotalQuestions(),
                        r.getDifficulty(),
                        verdict
                });
            }
        }
    }

    private void searchPlayer() {
        String input = JOptionPane.showInputDialog(this, "Enter Player ID to view details:");
        if (input != null && !input.isEmpty()) {
            try {
                int searchId = Integer.parseInt(input);
                
                ResultDAO dao = new ResultDAO();
                List<Result> allResults = dao.getAllResults();
                
                Optional<Result> match = allResults.stream()
                        .filter(r -> r.getUserId() == searchId)
                        .sorted((r1, r2) -> Integer.compare(r2.getScore(), r1.getScore()))
                        .findFirst();

                if (match.isPresent()) {
                    Result r = match.get();
                    String msg = "CN " + searchId + " (" + r.getUsername() + ") has top score " + r.getScore() + "/" + r.getTotalQuestions();
                    String fullMsg = "Full Details:\n" + 
                                     "Player: " + r.getUsername() + "\n" +
                                     "Level Played: " + r.getDifficulty() + "\n" +
                                     "Score: " + r.getScore();
                    
                    JOptionPane.showMessageDialog(this, msg + "\n\n" + fullMsg, "Player Details", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Player ID not found or no games played.", "Not Found", JOptionPane.WARNING_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid ID. Please enter a number.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}