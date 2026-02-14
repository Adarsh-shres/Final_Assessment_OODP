package com.quiz.view;

import com.quiz.dao.QuestionDAO;
import com.quiz.dao.ResultDAO;
import com.quiz.model.Question;
import com.quiz.model.Result;
import com.quiz.model.User;
import com.quiz.ui.Theme;

import javax.swing.*;
import java.awt.*;
import java.util.Collections;
import java.util.List;

public class QuizInterface extends JFrame {
    
    // Fixes the warning in your screenshot
    private static final long serialVersionUID = 1L; 

    private List<Question> questionList;
    private int currentIdx = 0;
    private int score = 0;
    private User user;
    private String playedLevel; // The level the user CHOSE to play

    private JLabel lblQuestion;
    private JRadioButton[] rbOptions = new JRadioButton[4];
    private ButtonGroup btnGroup;
    private JButton btnNext;

    // UPDATE: Constructor now asks for the specific level to play
    public QuizInterface(User user, String levelToPlay) {
        this.user = user;
        this.playedLevel = levelToPlay; // Store the choice

        loadQuestions(); 

        setTitle("Quiz - Playing " + playedLevel + " Difficulty");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 700, 500);

        JPanel contentPane = new JPanel();
        contentPane.setLayout(null);
        setContentPane(contentPane);
        Theme.apply(this);

        lblQuestion = new JLabel("Loading...");
        lblQuestion.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblQuestion.setBounds(50, 50, 600, 80);
        Theme.styleTitle(lblQuestion);
        contentPane.add(lblQuestion);

        btnGroup = new ButtonGroup();
        for (int i = 0; i < 4; i++) {
            rbOptions[i] = new JRadioButton();
            rbOptions[i].setBounds(50, 150 + (i * 50), 550, 40);
            rbOptions[i].setFont(new Font("Segoe UI", Font.PLAIN, 14));
            rbOptions[i].setBackground(Color.WHITE);
            rbOptions[i].setForeground(Color.BLACK);
            btnGroup.add(rbOptions[i]);
            contentPane.add(rbOptions[i]);
        }

        btnNext = new JButton("Next Question");
        btnNext.setBounds(500, 400, 150, 40);
        Theme.styleButton(btnNext);
        btnNext.addActionListener(e -> checkAnswerAndNext());
        contentPane.add(btnNext);

        if (questionList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No questions found for level: " + playedLevel);
            goBack();
        } else {
            displayQuestion();
        }
    }

    private void loadQuestions() {
        QuestionDAO dao = new QuestionDAO();
        // UPDATE: Load questions based on the CHOSEN level, not the User Profile level
        questionList = dao.getQuestionsByLevel(playedLevel);
        Collections.shuffle(questionList);
    }

    private void displayQuestion() {
        if (currentIdx < questionList.size()) {
            Question q = questionList.get(currentIdx);
            lblQuestion.setText("<html>Q" + (currentIdx + 1) + ": " + q.getText() + "</html>");
            String[] opts = q.getOptions();
            for (int i = 0; i < 4; i++) {
                rbOptions[i].setText(opts[i]);
                rbOptions[i].setActionCommand(String.valueOf((char) ('A' + i)));
            }
            btnGroup.clearSelection();

            if (currentIdx == questionList.size() - 1) {
                btnNext.setText("Finish Quiz");
            }
        } else {
            finishQuiz();
        }
    }

    private void checkAnswerAndNext() {
        if (btnGroup.getSelection() == null) {
            JOptionPane.showMessageDialog(this, "Please select an answer!");
            return;
        }

        String selected = btnGroup.getSelection().getActionCommand();
        if (selected.equals(questionList.get(currentIdx).getCorrectAnswer())) {
            score++;
        }

        currentIdx++;
        if (currentIdx < questionList.size()) {
            displayQuestion();
        } else {
            finishQuiz();
        }
    }

    private void finishQuiz() {
        ResultDAO dao = new ResultDAO();
        // UPDATE: Save the result using the playedLevel
        Result res = new Result(user.getId(), score, questionList.size(), playedLevel);
        dao.saveResult(res);

        JOptionPane.showMessageDialog(this, "Quiz Finished!\nScore: " + score + "/" + questionList.size());
        goBack();
    }

    private void goBack() {
        dispose();
        new UserDashboard(user).setVisible(true);
    }
}