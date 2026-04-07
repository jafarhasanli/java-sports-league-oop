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
public class SportsLeague {
    private List<SportsTeam> teams;

    public SportsLeague() {
        this.teams = new ArrayList<SportsTeam>();
    }
    
    public void addTeam(SportsTeam team){
        teams.add(team);
    }
    
    
    public List<SportsTeam> getTeamsWithNoAthletes(){
        List<SportsTeam>result = new ArrayList<SportsTeam>();
        
        for(SportsTeam team : teams){
            if(!team.hasAthletes()){
                result.add(team);
            }
        }
        return result;
    }
    
    public SportsTeam getLowestRatingTeam(){
        double minRating = Double.MAX_VALUE;
        SportsTeam lowestTeam = null;
        
        for(SportsTeam team : teams){
            double rating = team.getTotalPerformanceRating();
            if(rating < minRating){
                minRating = rating;
                lowestTeam = team;
            }
        }
        return lowestTeam;
    }
    
    
    public List<Athlete> getAllAthletes(){
        List<Athlete>allAthletes = new ArrayList<Athlete>();
        
        for(SportsTeam team : teams){
            allAthletes.addAll(team.getAthletes());
        }
        return allAthletes;
    }
    
    
    public double getMeanAthleteRating(){
        List<Athlete>allAthletes = getAllAthletes();
        if(allAthletes.isEmpty()){
            return 0.0;
        }
        double total = 0.0;
        for(Athlete athlete : allAthletes){
            total += athlete.getPerformanceRating();
        }
        return total / allAthletes.size();
    }
    
    
}
