public class GoalkeeperProfile extends PositionProfile{
	
	public CareerStats generateStats(Player player){
		CareerStats stats = new CareerStats();

		int appearances = generateAppearances(player);

		double multiplier = Math.pow(getRatingMultiplier(player), 2) * getClubMultiplier(player);
		
		int goals = 0;
		int assists = randomRange(1, 100) <= 10 ? 1 : 0;

		int cleanSheets = (int) Math.round(appearances 
				* (randomRange(15,40) / 100.0) * multiplier);

		cleanSheets = Math.min(cleanSheets, appearances);
		int yellowCards = (int) Math.round(appearances * randomRange(1,5) / 100.0);

		int redCards = randomRange(1,100) <= 5 ? 1 : 0;

		stats.setAppearances(appearances);
		stats.setGoals(goals);
		stats.setAssists(assists);
		stats.setCleanSheets(cleanSheets);
		stats.setYellowCards(yellowCards);
		stats.setRedCards(redCards);

		return stats;
	}

	public double evaluatePerformance(CareerStats stats, String position){
		if (stats.getAppearances() == 0) {
			return 1.0;
		}

		double cleanSheetsPerGame = (double) stats.getCleanSheets() / stats.getAppearances();

		return cleanSheetsPerGame / 0.25;
	}
}
