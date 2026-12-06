public class DefenderProfile extends PositionProfile{
	public CareerStats generateStats(Player player){
		CareerStats stats = new CareerStats();
		int appearances = generateAppearances(player);

		double multiplier = getRatingMultiplier(player) * getClubMultiplier(player);

		String position = player.getPosition();

		double goalRate;
		double assistRate;

		int yellowCards;
		int redCards;

		if (position.equals("CB")){
			goalRate = randomRange(1, 7) / 100.0;
			assistRate = randomRange(1,6) / 100.0;

			yellowCards = (int) Math.round(appearances * randomRange(10,24) / 100.0);
			redCards = randomRange(1,100) <= 35 ? 1 : 0;
		} else {
			// LB or RB
			goalRate = randomRange(1,6) / 100.0;
			assistRate = randomRange(6, 25) / 100.0;

			yellowCards = (int) Math.round(appearances * randomRange(7, 18) / 100.0);
			redCards = randomRange(1,100) <= 25 ? 1 : 0;
		}

		int goals = (int) Math.round(appearances * goalRate * multiplier);
		int assists = (int) Math.round(appearances * assistRate * multiplier);

		int cleanSheets = (int) Math.round(appearances * (randomRange(25, 50) / 100.0) * multiplier);

		cleanSheets = Math.min(cleanSheets, appearances);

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

		double goalsPerGame = (double) stats.getGoals() / stats.getAppearances();
		double assistsPerGame = (double) stats.getAssists() / stats.getAppearances();
		double cleanSheetsPerGame = (double) stats.getCleanSheets() / stats.getAppearances();

		double defensivePerformance = cleanSheetsPerGame / 0.375;

		if (position.equals("CB")){
			double attackingPerformance =
				(goalsPerGame + assistsPerGame) / 0.075;

			return defensivePerformance * 0.85 + attackingPerformance * 0.15;
		} else {
			// fullback
			double attackingPerformance = 
				(goalsPerGame + assistsPerGame) / 0.19;

			return defensivePerformance * 0.6 + attackingPerformance * 0.4;
		}
	}
}
