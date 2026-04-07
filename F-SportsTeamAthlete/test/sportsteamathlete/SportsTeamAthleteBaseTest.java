/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sportsteamathlete;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import java.util.List;

public class SportsTeamAthleteBaseTest {
    
    private SportsLeague league;
    private SportsTeam team1;
    private SportsTeam team2;
    private SportsTeam emptyTeam;
    private Athlete athlete1;
    private Athlete athlete2;
    private Athlete athlete3;
    
    @Before
    public void setUp() {
        league = new SportsLeague();
        team1 = new SportsTeam("Lions");
        team2 = new SportsTeam("Eagles");
        emptyTeam = new SportsTeam("Empty Team");
        
        athlete1 = new Athlete("Mike", 8, 7, 6);
        athlete2 = new Athlete("Sarah", 5, 6, 9);
        athlete3 = new Athlete("Alex", 9, 8, 7);
        
        athlete1.setTrainingStrategy(new PowerStrategy());
        athlete2.setTrainingStrategy(new SpeedStrategy());
        athlete3.setTrainingStrategy(new BalancedStrategy());
        
        team1.addAthlete(athlete1);
        team2.addAthlete(athlete2);
        
        league.addTeam(team1);
        league.addTeam(team2);
        league.addTeam(emptyTeam);
    }
    
    @Test
    public void testPowerStrategy() {
        assertEquals(15.0, athlete1.getPerformanceRating(), 0.01); // 8 + 7
    }
    
    @Test
    public void testSpeedStrategy() {
        assertEquals(18.0, athlete2.getPerformanceRating(), 0.01); // 2 * 9
    }
    
    @Test
    public void testBalancedStrategy() {
        assertEquals(8.0, athlete3.getPerformanceRating(), 0.01); // (9 + 8 + 7) / 3
    }
    
    @Test
    public void testStrategyChange() {
        athlete1.setTrainingStrategy(new BalancedStrategy());
        assertEquals(7.0, athlete1.getPerformanceRating(), 0.01); // (8 + 7 + 6) / 3
        
        athlete2.setTrainingStrategy(new PowerStrategy());
        assertEquals(11.0, athlete2.getPerformanceRating(), 0.01); // 5 + 6
    }
    
    @Test
    public void testTeamsWithNoAthletes() {
        List<SportsTeam> result = league.getTeamsWithNoAthletes();
        assertEquals(1, result.size());
        assertEquals(emptyTeam, result.get(0));
        
        // Add athlete to empty team
        emptyTeam.addAthlete(athlete3);
        result = league.getTeamsWithNoAthletes();
        assertEquals(0, result.size());
    }
    
    @Test
    public void testLowestRatingTeam() {
        SportsTeam lowest = league.getLowestRatingTeam();
        assertEquals(emptyTeam, lowest);
        
        // Add athlete to empty team
        emptyTeam.addAthlete(athlete3);
        lowest = league.getLowestRatingTeam();
        assertEquals(emptyTeam, lowest); // Now has lowest non-zero rating
    }
    
    @Test
    public void testMeanAthleteRating() {
        double mean = league.getMeanAthleteRating();
        assertEquals(16.5, mean, 0.01); // (15 + 18) / 2
        
        team1.addAthlete(athlete3);
        mean = league.getMeanAthleteRating();
        assertEquals(13.67, mean, 0.01); // (15 + 18 + 8) / 3
    }
    
    @Test
    public void testHasAthletes() {
        assertTrue(team1.hasAthletes());
        assertTrue(team2.hasAthletes());
        assertFalse(emptyTeam.hasAthletes());
    }
    
    @Test
    public void testTotalPerformanceRating() {
        assertEquals(15.0, team1.getTotalPerformanceRating(), 0.01);
        assertEquals(18.0, team2.getTotalPerformanceRating(), 0.01);
        assertEquals(0.0, emptyTeam.getTotalPerformanceRating(), 0.01);
        
        team1.addAthlete(athlete3);
        assertEquals(23.0, team1.getTotalPerformanceRating(), 0.01); // 15 + 8
    }
    
    @Test
    public void testAthleteAddRemove() {
        assertEquals(1, team1.getAthletes().size());
        team1.addAthlete(athlete3);
        assertEquals(2, team1.getAthletes().size());
        
        team1.removeAthlete(athlete1);
        assertEquals(1, team1.getAthletes().size());
        assertEquals(athlete3, team1.getAthletes().get(0));
    }
    
    @Test
    public void testGetAllAthletes() {
        List<Athlete> allAthletes = league.getAllAthletes();
        assertEquals(2, allAthletes.size());
        assertTrue(allAthletes.contains(athlete1));
        assertTrue(allAthletes.contains(athlete2));
        
        team1.addAthlete(athlete3);
        allAthletes = league.getAllAthletes();
        assertEquals(3, allAthletes.size());
    }
    
    @Test
    public void testEmptyLeagueMeanRating() {
        SportsLeague emptyLeague = new SportsLeague();
        assertEquals(0.0, emptyLeague.getMeanAthleteRating(), 0.01);
    }
    
    @Test
    public void testAthleteProperties() {
        assertEquals("Mike", athlete1.getName());
        assertEquals(8, athlete1.getStrength());
        assertEquals(7, athlete1.getEndurance());
        assertEquals(6, athlete1.getAgility());
    }
}
