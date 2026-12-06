public class ForwardProfile extends PositionProfile {
	public CareerStats generateStats(Player player){
		CareerStats stats = new CareerStats();

		int appearances = generateAppearances(player);

		double multiplier = getRatingMultiplier(player) * getClubMultiplier(player);

		double goalRate;
		double assistRate;

		if (player.getPosition().equals("ST")) {
			goalRate = randomRange(20,65) / 100.0;
			assistRate = randomRange(5,20) / 100.0;
		} else {
			goalRate = randomRange(12,45) / 100.0;
			assistRate = randomRange(12,35) / 100.0;
		}

		int goals = (int) Math.round(appearances * goalRate * multiplier);
		int assists = (int) Math.round(appearances * assistRate * multiplier);

		int yellowCards = (int) Math.round(appearances * randomRange(3, 12) / 100.0);
		int redCards = randomRange(1, 100) <= 15 ? 1 : 0;

		stats.setAppearances(appearances);
		stats.setGoals(goals);
		stats.setAssists(assists);
		stats.setYellowCards(yellowCards);
		stats.setRedCards(redCards);

		return stats;
	}

	public double evaluatePerformance(CareerStats stats, String position) {
		if (stats.getAppearances() == 0) {
			return 1.0;
		}

		double goalsPerGame = (double) stats.getGoals() / stats.getAppearances();
		double assistsPerGame = (double) stats.getAssists() / stats.getAppearances();

		if (position.equals("ST")){
			return (goalsPerGame + assistsPerGame * 0.5) / 0.45;
		} else {
			return(goalsPerGame + assistsPerGame) / 0.50;
		}
	}
} // end
