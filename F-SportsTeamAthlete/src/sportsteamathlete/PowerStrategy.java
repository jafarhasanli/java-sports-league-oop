/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Singleton.java to edit this template
 */
package sportsteamathlete;

/**
 *
 * @author v1j91s
 */
public class PowerStrategy implements TrainingStrategy {
    
    
    public PowerStrategy() {
    }
    
    
    
    @Override
    public double calculateRating(Athlete athlete){
        return athlete.getStrength() + athlete.getEndurance();
    }
}
