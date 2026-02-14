package com.quiz.view;

import com.quiz.dao.ResultDAO;
import com.quiz.model.Result;
import com.quiz.ui.Theme;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class StatsBoard extends JFrame {
    private static final long serialVersionUID = 1L;

    public StatsBoard() {
        setTitle("Leaderboard & Statistics");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 800, 600);
        
        Theme.apply(this);

        JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        setContentPane(tabbedPane);

        JPanel pnlLeaderboard = new JPanel(null);
        pnlLeaderboard.setBackground(Color.WHITE);
        
        JLabel lblTitle = new JLabel("High Scores by Level");
        lblTitle.setBounds(20, 10, 300, 30);
        Theme.styleTitle(lblTitle);
        pnlLeaderboard.add(lblTitle);

        createLeaderboardTable(pnlLeaderboard, "Beginner", 50);
        createLeaderboardTable(pnlLeaderboard, "Intermediate", 220);
        createLeaderboardTable(pnlLeaderboard, "Advanced", 390);
        
        tabbedPane.addTab("High Scores", pnlLeaderboard);

        JPanel pnlStats = new JPanel(null);
        pnlStats.setBackground(Color.WHITE);
        
        JLabel lblStatTitle = new JLabel("Statistical Summaries");
        lblStatTitle.setBounds(20, 20, 300, 30);
        Theme.styleTitle(lblStatTitle);
        pnlStats.add(lblStatTitle);

        JTextArea txtStats = new JTextArea();
        txtStats.setBounds(50, 70, 600, 400);
        txtStats.setFont(new Font("Monospaced", Font.PLAIN, 14));
        txtStats.setEditable(false);
        txtStats.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        pnlStats.add(txtStats);
        
        txtStats.setText(generateStatisticalReport());

        tabbedPane.addTab("Statistics", pnlStats);
    }

    private void createLeaderboardTable(JPanel panel, String level, int yPos) {
        JLabel lbl = new JLabel(level + " Top Scores:");
        lbl.setBounds(20, yPos, 200, 20);
        Theme.styleLabel(lbl);
        panel.add(lbl);

        String[] cols = {"Rank", "Player", "Score"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, yPos + 25, 740, 120);
        panel.add(scroll);

        ResultDAO dao = new ResultDAO();
        List<Result> allResults = dao.getAllResults();
        
        List<Result> levelResults = allResults.stream()
            .filter(r -> r.getDifficulty().equalsIgnoreCase(level))
            .sorted((r1, r2) -> Integer.compare(r2.getScore(), r1.getScore()))
            .limit(10)
            .collect(Collectors.toList());

        int rank = 1;
        for (Result r : levelResults) {
            model.addRow(new Object[]{ rank++, r.getUsername(), r.getScore() });
        }
    }

    private String generateStatisticalReport() {
        ResultDAO dao = new ResultDAO();
        List<Result> results = dao.getAllResults();

        StringBuilder sb = new StringBuilder();
        
        long totalPlayers = results.stream().map(Result::getUserId).distinct().count();
        sb.append("Total Number of Players: ").append(totalPlayers).append("\n\n");

        sb.append("Highest Scores Per Level:\n");
        sb.append("-------------------------\n");
        sb.append(getHighScoreString(results, "Beginner"));
        sb.append(getHighScoreString(results, "Intermediate"));
        sb.append(getHighScoreString(results, "Advanced"));
        
        return sb.toString();
    }

    private String getHighScoreString(List<Result> results, String level) {
        int max = results.stream()
                .filter(r -> r.getDifficulty().equalsIgnoreCase(level))
                .mapToInt(Result::getScore)
                .max()
                .orElse(0);
        return String.format("%-15s : %d\n", level, max);
    }
}