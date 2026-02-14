package com.quiz.view;

import com.quiz.dao.QuestionDAO;
import com.quiz.model.Question;
import com.quiz.ui.Theme;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class AdminPanel extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTextField txtQuestion, txtOptA, txtOptB, txtOptC, txtOptD;
    private JComboBox<String> comboCorrect, comboLevel;
    private JTable questionTable;
    private DefaultTableModel tableModel;
    
    private int selectedQuestionId = -1; 

    public AdminPanel() {
        setTitle("Admin Management Panel");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 900, 650);

        contentPane = new JPanel();
        contentPane.setLayout(null);
        setContentPane(contentPane);
        Theme.apply(this);

        JLabel lblTitle = new JLabel("Manage Quiz Questions");
        lblTitle.setBounds(350, 20, 300, 30);
        Theme.styleTitle(lblTitle);
        contentPane.add(lblTitle);

        JLabel lblQuest = new JLabel("Question:");
        lblQuest.setBounds(50, 70, 80, 20);
        Theme.styleLabel(lblQuest);
        contentPane.add(lblQuest);

        txtQuestion = new JTextField();
        txtQuestion.setBounds(140, 70, 400, 25);
        Theme.styleTextField(txtQuestion);
        contentPane.add(txtQuestion);

        addOptionField("Option A:", 110, txtOptA = new JTextField());
        addOptionField("Option B:", 150, txtOptB = new JTextField());
        addOptionField("Option C:", 190, txtOptC = new JTextField());
        addOptionField("Option D:", 230, txtOptD = new JTextField());

        JLabel lblCorrect = new JLabel("Correct:");
        lblCorrect.setBounds(50, 280, 80, 20);
        Theme.styleLabel(lblCorrect);
        contentPane.add(lblCorrect);

        String[] answers = { "A", "B", "C", "D" };
        comboCorrect = new JComboBox<>(answers);
        comboCorrect.setBounds(140, 280, 80, 25);
        contentPane.add(comboCorrect);

        JLabel lblLevel = new JLabel("Level:");
        lblLevel.setBounds(250, 280, 80, 20);
        Theme.styleLabel(lblLevel);
        contentPane.add(lblLevel);

        String[] levels = { "Beginner", "Intermediate", "Advanced" };
        comboLevel = new JComboBox<>(levels);
        comboLevel.setBounds(310, 280, 150, 25);
        contentPane.add(comboLevel);

        
        JButton btnAdd = new JButton("Add Question");
        btnAdd.setBounds(500, 280, 150, 35);
        Theme.styleButton(btnAdd);
        btnAdd.addActionListener(e -> saveQuestion());
        contentPane.add(btnAdd);

        JButton btnUpdate = new JButton("Update Selected");
        btnUpdate.setBounds(660, 280, 150, 35);
        Theme.styleButton(btnUpdate);
        btnUpdate.setBackground(Color.ORANGE);
        btnUpdate.setForeground(Color.BLACK);
        btnUpdate.addActionListener(e -> updateSelectedQuestion());
        contentPane.add(btnUpdate);

        
        String[] cols = { "ID", "Question", "Lvl", "Ans", "OptA", "OptB", "OptC", "OptD" };
        tableModel = new DefaultTableModel(cols, 0);
        questionTable = new JTable(tableModel);
        
        questionTable.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = questionTable.getSelectedRow();
                if (row != -1) {
                    selectedQuestionId = (int) tableModel.getValueAt(row, 0);
                    txtQuestion.setText(tableModel.getValueAt(row, 1).toString());
                    comboLevel.setSelectedItem(tableModel.getValueAt(row, 2).toString());
                    comboCorrect.setSelectedItem(tableModel.getValueAt(row, 3).toString());
                    txtOptA.setText(tableModel.getValueAt(row, 4).toString());
                    txtOptB.setText(tableModel.getValueAt(row, 5).toString());
                    txtOptC.setText(tableModel.getValueAt(row, 6).toString());
                    txtOptD.setText(tableModel.getValueAt(row, 7).toString());
                }
            }
        });

        JScrollPane scroll = new JScrollPane(questionTable);
        scroll.setBounds(50, 330, 800, 200);
        contentPane.add(scroll);

        loadQuestions();

        JButton btnDelete = new JButton("Delete Selected");
        btnDelete.setBounds(50, 550, 150, 30);
        Theme.styleButton(btnDelete);
        btnDelete.setBackground(Color.RED);
        btnDelete.setForeground(Color.WHITE);
        btnDelete.addActionListener(e -> deleteSelected());
        contentPane.add(btnDelete);

        JButton btnReports = new JButton("View Reports");
        btnReports.setBounds(220, 550, 150, 30);
        Theme.styleButton(btnReports);
        btnReports.addActionListener(e -> new AdminReportFrame().setVisible(true));
        contentPane.add(btnReports);
        
        JButton btnClear = new JButton("Clear Fields");
        btnClear.setBounds(390, 550, 150, 30);
        Theme.styleButton(btnClear);
        btnClear.addActionListener(e -> clearFields());
        contentPane.add(btnClear);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBounds(750, 20, 100, 30);
        Theme.styleButton(btnLogout);
        btnLogout.setBackground(Color.WHITE);
        btnLogout.setForeground(Color.BLACK);
        btnLogout.addActionListener(e -> {
            dispose();
            new com.quiz.ui.LoginFrame().setVisible(true);
        });
        contentPane.add(btnLogout);
    }

    private void loadQuestions() {
        QuestionDAO dao = new QuestionDAO();
        List<Question> list = dao.getAllQuestions();
        tableModel.setRowCount(0);
        for (Question q : list) {
            tableModel.addRow(new Object[] { 
                q.getId(), q.getText(), q.getDifficulty(), q.getCorrectAnswer(),
                q.getOptions()[0], q.getOptions()[1], q.getOptions()[2], q.getOptions()[3]
            });
        }
    }

    private void deleteSelected() {
        int row = questionTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a question to delete.");
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        if (new QuestionDAO().deleteQuestion(id)) {
            JOptionPane.showMessageDialog(this, "Deleted!");
            loadQuestions();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Error deleting.");
        }
    }

    private void saveQuestion() {
        if (!validateInput()) return;

        String[] options = { txtOptA.getText(), txtOptB.getText(), txtOptC.getText(), txtOptD.getText() };
        Question newQ = new Question(0, txtQuestion.getText(), options, 
                                     comboCorrect.getSelectedItem().toString(), 
                                     comboLevel.getSelectedItem().toString());
        
        if (new QuestionDAO().addQuestion(newQ)) {
            JOptionPane.showMessageDialog(this, "Question Saved!");
            clearFields();
            loadQuestions();
        } else {
            JOptionPane.showMessageDialog(this, "Database Error", "Error", 0);
        }
    }
    
    private void updateSelectedQuestion() {
        if (selectedQuestionId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row from the table first!");
            return;
        }
        if (!validateInput()) return;

        String[] options = { txtOptA.getText(), txtOptB.getText(), txtOptC.getText(), txtOptD.getText() };
        Question q = new Question(selectedQuestionId, txtQuestion.getText(), options, 
                                     comboCorrect.getSelectedItem().toString(), 
                                     comboLevel.getSelectedItem().toString());
        
        if (new QuestionDAO().updateQuestion(q)) {
            JOptionPane.showMessageDialog(this, "Question Updated!");
            clearFields();
            loadQuestions();
        } else {
            JOptionPane.showMessageDialog(this, "Update Failed", "Error", 0);
        }
    }

    private boolean validateInput() {
        if (txtQuestion.getText().isEmpty() || txtOptA.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", 0);
            return false;
        }
        return true;
    }

    private void clearFields() {
        txtQuestion.setText("");
        txtOptA.setText("");
        txtOptB.setText("");
        txtOptC.setText("");
        txtOptD.setText("");
        questionTable.clearSelection();
        selectedQuestionId = -1;
    }

    private void addOptionField(String label, int y, JTextField field) {
        JLabel lbl = new JLabel(label);
        lbl.setBounds(50, y, 80, 20);
        Theme.styleLabel(lbl);
        contentPane.add(lbl);
        field.setBounds(140, y, 400, 25);
        Theme.styleTextField(field);
        contentPane.add(field);
    }
}