/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sportsteamathlete;

/**
 *
 * @author v1j91s
 */
public class Athlete {
    private String name;
    private int strength;
    private int endurance;
    private int agility;

    private TrainingStrategy trainingStrategy;

    public Athlete(String name, int strength, int endurance, int agility) {
        this.name = name;
        this.strength = strength;
        this.endurance = endurance;
        this.agility = agility;
        this.trainingStrategy = null;
        
    }

    public void setTrainingStrategy(TrainingStrategy trainingStrategy) {
        this.trainingStrategy = trainingStrategy;
    }
    
    public double getPerformanceRating(){
        return trainingStrategy.calculateRating(this);
    }

    public String getName() {
        return name;
    }

    public int getStrength() {
        return strength;
    }

    public int getEndurance() {
        return endurance;
    }

    public int getAgility() {
        return agility;
    }

 
    
    
    
    
    
}
