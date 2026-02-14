package com.quiz.test;

import static org.junit.Assert.*;
import org.junit.Test;
import com.quiz.model.Question;

public class QuestionTest {

    @Test
    public void testQuestionCreation() {
        String[] options = {"A", "B", "C", "D"};
        Question q = new Question(1, "What is Java?", options, "A", "Beginner");

        assertEquals("Question text should match", "What is Java?", q.getText());
        assertEquals("Difficulty should be Beginner", "Beginner", q.getDifficulty());
        assertEquals("Correct answer should be A", "A", q.getCorrectAnswer());
    }

    @Test
    public void testOptionIntegrity() {
        String[] options = {"Option 1", "Option 2", "Option 3", "Option 4"};
        Question q = new Question(1, "Test", options, "B", "Intermediate");

        assertNotNull("Options array should not be null", q.getOptions());
        assertEquals("Should have 4 options", 4, q.getOptions().length);
        assertEquals("Second option should be Option 2", "Option 2", q.getOptions()[1]);
    }
}