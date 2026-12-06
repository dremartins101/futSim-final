import java.util.ArrayList;

public class ClubDatabase {
	public static ArrayList<Club> createClubs() {
		ArrayList<Club> clubs = new ArrayList<Club>();

		// Premier League
		clubs.add(new Club("Liverpool", "England", "Premier League", 95, 94, 90));
		clubs.add(new Club("Manchester City", "England", "Premier League", 95, 98, 93));
        	clubs.add(new Club("Manchester United", "England", "Premier League", 92, 95, 76));
        	clubs.add(new Club("Arsenal", "England", "Premier League", 92, 92, 88));
        	clubs.add(new Club("Chelsea", "England", "Premier League", 90, 94, 83));
        	clubs.add(new Club("Aston Villa", "England", "Premier League", 78, 80, 65));
        	clubs.add(new Club("Crystal Palace", "England", "Premier League", 65, 72, 35));
        	clubs.add(new Club("Fulham", "England", "Premier League", 62, 70, 30));	

		// LaLiga
		clubs.add(new Club("Real Madrid", "Spain", "La Liga", 99, 97, 95));
        	clubs.add(new Club("Barcelona", "Spain", "La Liga", 97, 90, 93));
        	clubs.add(new Club("Atletico Madrid", "Spain", "La Liga", 88, 85, 80));
        	clubs.add(new Club("Athletic Bilbao", "Spain", "La Liga", 78, 70, 55));
        	clubs.add(new Club("Real Betis", "Spain", "La Liga", 72, 65, 40));
        	clubs.add(new Club("Valencia", "Spain", "La Liga", 76, 60, 35));
        	clubs.add(new Club("Getafe", "Spain", "La Liga", 58, 52, 20));

		// Serie A (6)
        	clubs.add(new Club("AC Milan", "Italy", "Serie A", 90, 82, 80));
        	clubs.add(new Club("Inter Milan", "Italy", "Serie A", 92, 85, 88));
        	clubs.add(new Club("Juventus", "Italy", "Serie A", 91, 85, 83));
        	clubs.add(new Club("Napoli", "Italy", "Serie A", 85, 78, 85));
        	clubs.add(new Club("Roma", "Italy", "Serie A", 83, 75, 65));
       	 	clubs.add(new Club("Bologna", "Italy", "Serie A", 68, 62, 40));

        	// Bundesliga (6)
        	clubs.add(new Club("Bayern Munich", "Germany", "Bundesliga", 97, 95, 95));
        	clubs.add(new Club("Borussia Dortmund", "Germany", "Bundesliga", 88, 83, 80));
        	clubs.add(new Club("Bayer Leverkusen", "Germany", "Bundesliga", 85, 80, 83));
        	clubs.add(new Club("RB Leipzig", "Germany", "Bundesliga", 81, 82, 72));
        	clubs.add(new Club("Eintracht Frankfurt", "Germany", "Bundesliga", 76, 72, 55));
        	clubs.add(new Club("Werder Bremen", "Germany", "Bundesliga", 66, 58, 30));

        	// Ligue 1 (4)
        	clubs.add(new Club("Paris Saint-Germain", "France", "Ligue 1", 95, 98, 96));
        	clubs.add(new Club("Marseille", "France", "Ligue 1", 82, 76, 65));
        	clubs.add(new Club("Lyon", "France", "Ligue 1", 79, 65, 55));
        	clubs.add(new Club("Nice", "France", "Ligue 1", 69, 65, 40));

        	// Primeira Liga (4)
        	clubs.add(new Club("Benfica", "Portugal", "Primeira Liga", 84, 75, 88));
        	clubs.add(new Club("Porto", "Portugal", "Primeira Liga", 83, 72, 86));
        	clubs.add(new Club("Sporting CP", "Portugal", "Primeira Liga", 83, 73, 88));
        	clubs.add(new Club("Braga", "Portugal", "Primeira Liga", 69, 60, 45));

        	// Eredivisie (3)
        	clubs.add(new Club("Ajax", "Netherlands", "Eredivisie", 84, 70, 85));
        	clubs.add(new Club("PSV", "Netherlands", "Eredivisie", 82, 72, 88));
        	clubs.add(new Club("Feyenoord", "Netherlands", "Eredivisie", 80, 68, 82));

        	// Brasileirao (7)
        	clubs.add(new Club("Palmeiras", "Brazil", "Brasileirao", 84, 77, 88));
        	clubs.add(new Club("Flamengo", "Brazil", "Brasileirao", 85, 82, 90));
        	clubs.add(new Club("Corinthians", "Brazil", "Brasileirao", 80, 65, 62));
        	clubs.add(new Club("Sao Paulo", "Brazil", "Brasileirao", 80, 68, 65));
        	clubs.add(new Club("Santos", "Brazil", "Brasileirao", 77, 58, 45));
        	clubs.add(new Club("Gremio", "Brazil", "Brasileirao", 76, 65, 60));
        	clubs.add(new Club("Bahia", "Brazil", "Brasileirao", 65, 70, 45));

        	// Argentine Primera Division (4)
        	clubs.add(new Club("Boca Juniors", "Argentina", "Primera Division", 83, 65, 85));
        	clubs.add(new Club("River Plate", "Argentina", "Primera Division", 85, 70, 88));
        	clubs.add(new Club("Racing Club", "Argentina", "Primera Division", 75, 58, 70));
        	clubs.add(new Club("Rosario Central", "Argentina", "Primera Division", 64, 48, 40));

        	// MLS (5)
        	clubs.add(new Club("Inter Miami", "USA", "MLS", 76, 85, 80));
        	clubs.add(new Club("LA Galaxy", "USA", "MLS", 73, 78, 75));
        	clubs.add(new Club("LAFC", "USA", "MLS", 72, 78, 80));
        	clubs.add(new Club("Atlanta United", "USA", "MLS", 65, 72, 50));
        	clubs.add(new Club("Orlando City", "USA", "MLS", 60, 65, 50));

        	// Liga MX (2)
        	clubs.add(new Club("Club America", "Mexico", "Liga MX", 78, 75, 90));
        	clubs.add(new Club("Tigres", "Mexico", "Liga MX", 76, 73, 82));

        	// Saudi Pro League (4)
        	clubs.add(new Club("Al Hilal", "Saudi Arabia", "Saudi Pro League", 82, 98, 93));
        	clubs.add(new Club("Al Nassr", "Saudi Arabia", "Saudi Pro League", 80, 96, 85));
        	clubs.add(new Club("Al Ittihad", "Saudi Arabia", "Saudi Pro League", 78, 94, 85));
       	 	clubs.add(new Club("Al Ahli", "Saudi Arabia", "Saudi Pro League", 76, 92, 78));

		return clubs;
	}
} // end
