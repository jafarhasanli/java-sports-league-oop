/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sportsteamathlete;

/**
 *
 * @author v1j91s
 */
public class BalancedStrategy implements TrainingStrategy {
    
    
    public BalancedStrategy() {
    }
    
   
    @Override
    public double calculateRating(Athlete athlete){
        return (athlete.getStrength() + athlete.getEndurance() + athlete.getAgility()) / 3.0;
    }
    
}
