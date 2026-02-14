package com.quiz.test;

import static org.junit.Assert.*;
import org.junit.Test;
import com.quiz.model.Competitor;
import com.quiz.model.Name;

public class CompetitorTest {

    @Test
    public void testOverallScoreCalculation() {

        int[] scores = {1, 2, 3, 4, 5};
        Name name = new Name("John", "D", "Doe");
        Competitor c = new Competitor(100, name, "Beginner", 20, scores);
        
        double result = c.getOverallScore();
        assertEquals("Average should drop min/max and be 3.0", 3.0, result, 0.001);
    }

    @Test
    public void testScoreWithIdenticalValues() {

        int[] scores = {5, 5, 5, 5, 5};
        Name name = new Name("Jane", "", "Doe");
        Competitor c = new Competitor(101, name, "Advanced", 22, scores);
        
        assertEquals("Average should be 5.0", 5.0, c.getOverallScore(), 0.001);
    }

    @Test
    public void testShortDetailsFormat() {
        int[] scores = {1, 2, 3, 4, 5};
        Name name = new Name("John", "D", "Doe");
        Competitor c = new Competitor(100, name, "Beginner", 20, scores);

        String expected = "CN 100 (JDD) has overall score 3.0.";
        assertEquals(expected, c.getShortDetails());
    }
}