package com.quiz.model;

import java.util.Arrays;

/**
 * Represents a quiz competitor.
 * This class handles the scoring logic where the highest and lowest scores 
 * are excluded from the final calculation.
 */
public class Competitor {
    private int competitorID;
    private Name name;
    private String level;
    private int age;
    private int[] scores;

    /**
     * Constructs a new Competitor with necessary profile data and score array.
     */
    public Competitor(int id, Name name, String level, int age, int[] scores) {
        this.competitorID = id;
        this.name = name;
        this.level = level;
        this.age = age;
        this.scores = scores;
    }

    /**
     * Calculates the overall score by finding the sum, subtracting the 
     * minimum and maximum values, and averaging the remainder.
     * @return the calculated overall score as a double.
     */
    public double getOverallScore() {
        if (scores == null || scores.length < 3) return 0.0;
        
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        double sum = 0;

        for (int s : scores) {
            if (s < min) min = s;
            if (s > max) max = s;
            sum += s;
        }
        
        return (sum - min - max) / (scores.length - 2);
    }

    /**
     * Generates a detailed string including the competitor's full profile and overall score.
     * @return a formatted multi-line string of full details.
     */
    public String getFullDetails() {
        return "Competitor number " + competitorID + ", name " + name.getFullName() + ".\n" +
               name.getFullName() + " is a " + level + " aged " + age + 
               " and received these scores: " + Arrays.toString(scores) + 
               ".\nThis gives an overall score of " + String.format("%.1f", getOverallScore()) + ".";
    }

    /**
     * Generates a concise summary string using initials and the overall score.
     * @return a short summary string.
     */
    public String getShortDetails() {
        return "CN " + competitorID + " (" + name.getInitials() + ") has overall score " + String.format("%.1f", getOverallScore()) + ".";
    }
    
    // Standard getters can remain uncommented if they are self-explanatory
    public int[] getScoreArray() { return scores; }
    public Name getName() { return name; }
    public String getLevel() { return level; }
    public int getAge() { return age; }
    public int getId() { return competitorID; }
}