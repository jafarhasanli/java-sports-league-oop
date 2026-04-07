/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sportsteamathlete;
import java.util.*;
/**
 *
 * @author v1j91s
 */
public class SportsTeam {
    private String name;
    private List<Athlete>athletes;
    private List<Equipment>equipments;
    

    public SportsTeam(String name) {
        this.name = name;
        athletes = new ArrayList<Athlete>();
        equipments = new ArrayList<Equipment>();
    }
    
    public void addAthlete(Athlete athlete){
        athletes.add(athlete);
    }
    
    public void removeAthlete(Athlete athlete){
        athletes.remove(athlete);
    }
    
    public double getTotalPerformanceRating(){
        double total = 0.0;
        for(Athlete athlete : athletes){
            total += athlete.getPerformanceRating();
        }
        return total;
    }
    
    public boolean hasAthletes(){
        return !(athletes.isEmpty());
    }

    public String getName() {
        return name;
    }

    public List<Athlete> getAthletes() {
        return athletes;
    }
    
    public void addEquipment(Equipment equipment){
        equipments.add(equipment);
        
    }
    
    public double getTotalTrainingFacilityMaintenanceCost(){
        double total = 0.0;
        
        for(Equipment equipment : equipments){
            total += equipment.calculateMaintenanceCost();
        }
        return total;
    }

    public List<Equipment> getEquipment() {
        return equipments;
    }

    
    
    
}
