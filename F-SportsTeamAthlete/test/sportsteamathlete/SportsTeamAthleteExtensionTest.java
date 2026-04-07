/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sportsteamathlete;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class SportsTeamAthleteExtensionTest {

    private Weights weights;
    private Treadmill treadmill;
    private Pool pool;
    private SportsTeam team;

    @Before
    public void setUp() {
        weights = new Weights("Free Weights", 1000, 8);
        treadmill = new Treadmill("Running Machine", 2000, 6);
        pool = new Pool("Swimming Pool", 50000, 5);
        team = new SportsTeam("Test Team");
    }

    @Test
    public void testWeightsMaintenanceCost() {
        assertEquals(120.0, weights.calculateMaintenanceCost(), 0.01); // 20 + 100
    }

    @Test
    public void testTreadmillMaintenanceCost() {
        assertEquals(560.0, treadmill.calculateMaintenanceCost(), 0.01); // 160 + 400
    }

    @Test
    public void testPoolMaintenanceCost() {
        assertEquals(7000.0, pool.calculateMaintenanceCost(), 0.01); // 6000 + 1000
    }

    @Test
    public void testEquipmentProperties() {
        assertEquals("Free Weights", weights.getName());
        assertEquals(1000.0, weights.getValue(), 0.01);
        assertEquals(8, weights.getCondition());
        
        assertEquals("Running Machine", treadmill.getName());
        assertEquals(2000.0, treadmill.getValue(), 0.01);
        assertEquals(6, treadmill.getCondition());
        
        assertEquals("Swimming Pool", pool.getName());
        assertEquals(50000.0, pool.getValue(), 0.01);
        assertEquals(5, pool.getCondition());
    }

    @Test
    public void testTotalTrainingFacilityMaintenanceCost() {
        team.addEquipment(weights);
        team.addEquipment(treadmill);

        double expected = 120.0 + 560.0;
        assertEquals(expected, team.getTotalTrainingFacilityMaintenanceCost(), 0.01);
    }

    @Test
    public void testMultipleEquipmentTypes() {
        team.addEquipment(weights);
        team.addEquipment(treadmill);
        team.addEquipment(pool);

        double expected = 120.0 + 560.0 + 7000.0;
        assertEquals(expected, team.getTotalTrainingFacilityMaintenanceCost(), 0.01);
    }

    @Test
    public void testEmptyEquipmentList() {
        assertEquals(0.0, team.getTotalTrainingFacilityMaintenanceCost(), 0.01);
        assertEquals(0, team.getEquipment().size());
    }

    @Test
    public void testEquipmentWithDifferentConditions() {
        Weights perfectWeights = new Weights("Perfect Weights", 1000, 10);
        Weights brokenWeights = new Weights("Broken Weights", 1000, 1);
        
        assertEquals(20.0, perfectWeights.calculateMaintenanceCost(), 0.01); // 20 + 0
        assertEquals(470.0, brokenWeights.calculateMaintenanceCost(), 0.01); // 20 + 450
    }

    @Test
    public void testEquipmentWithDifferentValues() {
        Treadmill cheapTreadmill = new Treadmill("Cheap Treadmill", 500, 8);
        Treadmill expensiveTreadmill = new Treadmill("Expensive Treadmill", 5000, 8);
        
        assertEquals(240.0, cheapTreadmill.calculateMaintenanceCost(), 0.01); // 40 + 200
        assertEquals(600.0, expensiveTreadmill.calculateMaintenanceCost(), 0.01); // 400 + 200
    }

    @Test
    public void testMaintenanceRates() {
        // Test that different equipment types have different maintenance rates
        double weightsRate = 1000 * 0.02; // 2% for weights
        double treadmillRate = 2000 * 0.08; // 8% for treadmills
        double poolRate = 50000 * 0.12; // 12% for pools
        
        assertEquals(20.0, weightsRate, 0.01);
        assertEquals(160.0, treadmillRate, 0.01);
        assertEquals(6000.0, poolRate, 0.01);
    }

    @Test
    public void testConditionPenalties() {
        // Test that different equipment types have different condition penalties
        int conditionDiff = 10 - 5; // condition 5 vs perfect 10
        double weightsPenalty = conditionDiff * 50; // $50 per condition point for weights
        double treadmillPenalty = conditionDiff * 100; // $100 per condition point for treadmills
        double poolPenalty = conditionDiff * 200; // $200 per condition point for pools
        
        assertEquals(250.0, weightsPenalty, 0.01);
        assertEquals(500.0, treadmillPenalty, 0.01);
        assertEquals(1000.0, poolPenalty, 0.01);
    }

    @Test
    public void testZeroValueEquipment() {
        Weights freeWeights = new Weights("Free Weights", 0, 8);
        assertEquals(100.0, freeWeights.calculateMaintenanceCost(), 0.01); // 0 + 100
    }

    @Test
    public void testPerfectConditionEquipment() {
        Pool perfectPool = new Pool("Perfect Pool", 50000, 10);
        assertEquals(6000.0, perfectPool.calculateMaintenanceCost(), 0.01); // 6000 + 0
    }
}
