package com.quiz.manager;

import com.quiz.model.Competitor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Manager class responsible for processing collections of Competitor objects.
 * Provides analytical methods to find top performers and generate score frequency reports.
 */
public class CompetitorList {
    private ArrayList<Competitor> competitors;

    /**
     * Constructs a manager with a provided list of competitors.
     * @param competitors An ArrayList of Competitor objects to process.
     */
    public CompetitorList(ArrayList<Competitor> competitors) {
        this.competitors = competitors;
    }

    /**
     * Identifies the competitor with the highest overall score in the current list.
     * @return The Competitor object with the highest score, or null if the list is empty.
     */
    public Competitor getTopPerformer() {
        if (competitors.isEmpty()) return null;
        Competitor top = competitors.get(0);
        for (Competitor c : competitors) {
            if (c.getOverallScore() > top.getOverallScore()) {
                top = c;
            }
        }
        return top;
    }

    /**
     * Generates a formatted report showing how often each individual score (0-5) occurs.
     * This fulfills the requirement for a frequency distribution report.
     * @return A String containing the frequency statistics for individual scores.
     */
    public String getFrequencyReport() {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int i = 0; i <= 5; i++) counts.put(i, 0);

        for (Competitor c : competitors) {
            for (int s : c.getScoreArray()) {
                counts.put(s, counts.getOrDefault(s, 0) + 1);
            }
        }

        StringBuilder sb = new StringBuilder("Frequency of Individual Scores:\n");
        for (int i = 0; i <= 5; i++) {
            sb.append("Score ").append(i).append(": ").append(counts.get(i)).append("\n");
        }
        return sb.toString();
    }
}