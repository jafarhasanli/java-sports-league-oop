/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sportsteamathlete;

/**
 *
 * @author v1j91s
 */
public class Treadmill extends Equipment{

    public Treadmill(String name, int value, int condition) {
        super(name, value, condition);
    }
    

   
    
    @Override
    public double calculateMaintenanceCost(){
        return value * 0.08 + (10 - condition) * 100;
    }
    
}
