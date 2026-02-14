package com.quiz.view;

import com.quiz.dao.ResultDAO;
import com.quiz.model.Result;
import com.quiz.ui.Theme;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class AdminReportFrame extends JFrame {
    private static final long serialVersionUID = 1L; 
 
    public AdminReportFrame() {
        setTitle("All User Reports");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(150, 150, 800, 500);

        JPanel contentPane = new JPanel();
        contentPane.setLayout(null);
        setContentPane(contentPane);
        Theme.apply(this);

        JLabel lblTitle = new JLabel("All Quiz Results");
        lblTitle.setBounds(0, 20, 800, 30);
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        Theme.styleTitle(lblTitle);
        contentPane.add(lblTitle);

        String[] cols = { "Username", "Score", "Total", "Level", "Date" };
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(40, 70, 700, 350);
        contentPane.add(scroll);

        loadResults(model);

        JButton btnClose = new JButton("Close");
        btnClose.setBounds(350, 430, 100, 30);
        Theme.styleButton(btnClose);
        btnClose.addActionListener(e -> dispose());
        contentPane.add(btnClose);
    }

    private void loadResults(DefaultTableModel model) {
        ResultDAO dao = new ResultDAO();
        List<Result> results = dao.getAllResults();
        model.setRowCount(0);
        for (Result r : results) {
            model.addRow(new Object[] {
                    r.getUsername() != null ? r.getUsername() : "ID:" + r.getUserId(),
                    r.getScore(),
                    r.getTotalQuestions(),
                    r.getDifficulty(),
                    r.getDateTaken()
            });
        }
    }
}
