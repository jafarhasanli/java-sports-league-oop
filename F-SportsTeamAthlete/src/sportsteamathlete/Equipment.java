/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sportsteamathlete;

/**
 *
 * @author v1j91s
 */
public abstract class Equipment {
    
    protected int value;
    protected int condition;
    protected String name;

    public Equipment( String name, int value, int condition) {
        this.value = value;
        this.condition = condition;
        this.name = name;
    }

    public int getValue() {
        return value;
    }

    public int getCondition() {
        return condition;
    }

    public String getName() {
        return name;
    }
    
    
    
    
    

    
    
    
    public abstract double calculateMaintenanceCost();
    
    
}
