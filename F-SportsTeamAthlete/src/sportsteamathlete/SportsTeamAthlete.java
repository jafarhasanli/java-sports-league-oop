package sportsteamathlete;


public class SportsTeamAthlete {

    public static void main(String[] args) {
        SportsLeague league = new SportsLeague();

        SportsTeam team1 = new SportsTeam("Lions");
        Athlete athlete1 = new Athlete("Mike", 8, 7, 6);
        athlete1.setTrainingStrategy(new PowerStrategy());
        team1.addAthlete(athlete1);

        SportsTeam team2 = new SportsTeam("Eagles");
        Athlete athlete2 = new Athlete("Sarah", 5, 6, 9);
        athlete2.setTrainingStrategy(new SpeedStrategy());
        team2.addAthlete(athlete2);

        SportsTeam emptyTeam = new SportsTeam("Empty Team");

        league.addTeam(team1);
        league.addTeam(team2);
        league.addTeam(emptyTeam);

        System.out.println("=== Base Exercise Results ===");
        System.out.println("Teams with no athletes:");
        for (SportsTeam team : league.getTeamsWithNoAthletes()) {
            System.out.println("- " + team.getName());
        }

        SportsTeam lowest = league.getLowestRatingTeam();
        System.out.println("Team with lowest rating: " + lowest.getName() + " (Rating: " + lowest.getTotalPerformanceRating() + ")");

        double meanRating = league.getMeanAthleteRating();
        System.out.println("Mean athlete rating: " + meanRating);

        System.out.println("\n=== Extension Results ===");
        Weights weights = new Weights("Free Weights", 1000, 8);
        Treadmill treadmill = new Treadmill("Running Machine", 2000, 6);
        Pool pool = new Pool("Swimming Pool", 50000, 5);

        team1.addEquipment(weights);
        team1.addEquipment(treadmill);
        team2.addEquipment(pool);

        System.out.println("Total training facility maintenance cost for " + team1.getName() + ": $" + team1.getTotalTrainingFacilityMaintenanceCost());
        System.out.println("Total training facility maintenance cost for " + team2.getName() + ": $" + team2.getTotalTrainingFacilityMaintenanceCost());
    }

}
