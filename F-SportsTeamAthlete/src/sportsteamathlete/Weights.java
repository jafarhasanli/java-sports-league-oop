/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sportsteamathlete;

/**
 *
 * @author v1j91s
 */
public class Weights extends Equipment{

    public Weights(String name, int value, int condition) {
        super( name, value, condition);
    }
    

   
    
    @Override
    public double calculateMaintenanceCost(){
        return value * 0.02 + (10 - condition) * 50;
    }
}
