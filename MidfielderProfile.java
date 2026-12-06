public class MidfielderProfile extends PositionProfile{
	public CareerStats generateStats(Player player){
		CareerStats stats = new CareerStats();

		int appearances = generateAppearances(player);

		double multiplier = getRatingMultiplier(player) * getClubMultiplier(player);

		String position = player.getPosition();

		double goalRate;
		double assistRate;

		int yellowCards;
		int redCards;
		int cleanSheets = 0;

		if (position.equals("CAM")){
			goalRate = randomRange(10,35) / 100.0;
			assistRate = randomRange(15,40) / 100.0;

			yellowCards = (int) Math.round(appearances * randomRange(3, 12) / 100.0);
			redCards = randomRange(1, 100) <= 15 ? 1 : 0;
		} else if (position.equals("CM")){
			goalRate = randomRange(5,20) / 100.0;
			assistRate = randomRange(10,30) / 100.0;

			yellowCards = (int) Math.round(appearances * randomRange(6,18) / 100.0);
			redCards = randomRange(1,100) <= 20 ? 1 : 0;

		} else {
			// cdm
			goalRate = randomRange(1,10) / 100.0;
			assistRate = randomRange(4,18) / 100.0;
			
			cleanSheets = (int) Math.round(appearances * (randomRange(20,45) / 100.0) * multiplier);
		       cleanSheets = Math.min(cleanSheets, appearances);	

			yellowCards = (int) Math.round(appearances * randomRange(10,25) / 100.0);
			redCards = randomRange(1,100) <= 30 ? 1 : 0;
		}

		int goals = (int) Math.round(appearances * goalRate * multiplier);
        	int assists = (int) Math.round(appearances * assistRate * multiplier);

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

		if (position.equals("CAM")){
			return (goalsPerGame + assistsPerGame) / 0.50;
		} else if (position.equals("CM")){
			return (goalsPerGame + assistsPerGame) / 0.325;
		} else {
			// cdm
			double cleanSheetsPerGame = 
				(double) stats.getCleanSheets() / stats.getAppearances();

			double attackingPerformance = 
					(goalsPerGame + assistsPerGame) / 0.165;

			double defensivePerformance = 
			cleanSheetsPerGame / 0.325;

		return attackingPerformance * 0.4 + defensivePerformance * 0.6;	

		}
	}
}
