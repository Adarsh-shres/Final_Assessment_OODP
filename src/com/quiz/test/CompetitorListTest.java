package com.quiz.test;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import java.util.ArrayList;
import com.quiz.manager.CompetitorList;
import com.quiz.model.Competitor;
import com.quiz.model.Name;

public class CompetitorListTest {

    private CompetitorList listManager;

    @Before
    public void setUp() {
        ArrayList<Competitor> mockList = new ArrayList<>();
        
        mockList.add(new Competitor(1, new Name("Low", "", "Score"), "Beginner", 18, new int[]{1, 2, 3, 4, 5}));
        
        mockList.add(new Competitor(2, new Name("High", "", "Score"), "Advanced", 25, new int[]{5, 5, 5, 5, 5}));
        
        listManager = new CompetitorList(mockList);
    }

    @Test
    public void testGetTopPerformer() {
        Competitor top = listManager.getTopPerformer();
        assertNotNull("Top performer should not be null", top);
        assertEquals("High Score should be the winner", 2, top.getId());
        assertEquals("Winner score should be 5.0", 5.0, top.getOverallScore(), 0.001);
    }

    @Test
    public void testFrequencyReport() {
        String report = listManager.getFrequencyReport();
        assertTrue("Report should contain frequency counts", report.contains("Score 5"));
    }
}