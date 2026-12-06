import java.util.Random;

public abstract class PositionProfile {
	protected Random random = new Random();

	public abstract CareerStats generateStats(Player player);

	public abstract double evaluatePerformance(CareerStats stats, String position);

	protected int randomRange(int min, int max){
		return random.nextInt(max - min + 1) + min;
	}

	protected int generateAppearances(Player player) {
		int chance = randomRange(1,100);

		// Major injury
		if (chance <= 5) {
			return randomRange(10,34);
		}

		// Minor inj
		if (chance <= 15){
			return randomRange(35, 59);
		}

		// Normal
		if (player.getAge() < 20) {
			return randomRange(40, 80);
		}

		return randomRange(60,100);
	}

	protected double getRatingMultiplier(Player player){
		return player.getRating() / 75.0;
	}

	protected double getClubMultiplier(Player player) {
		double reputation = player.getCurrentClub().getReputation();

		// Better teammates
		double teammateBonus = 0.8 + reputation / 250.0;

		// More dif. comp.
		double competitionDifficulty = 07. + reputation / 250.0;

		return teammateBonus / competitionDifficulty;
	}

	public void updatePlayerRating(Player player, CareerStats stats){
		int age = player.getAge();
		int change = 0;

		double performance = evaluatePerformance(stats, player.getPosition());
		
		// Development/decline based on age
		if (age < 22){
			change = randomRange(2, 5);
		} else if (age < 26) {
			change = randomRange(1,3);
		} else if (age < 30){
			change = randomRange(0,2);
		} else if (age < 34) {
			change = randomRange(-3,-1);
		} else if (age < 38) {
			change = randomRange(-5,-3);
		} else {
			change = randomRange(-7,-4);
		}

		// Performance

		if (performance >= 1.4){
			change += 3;
		} else if (performance >= 1.1){
			change += 1;
		} else if (performance < 0.6) {
			change -= 3;
		} else if (performance < 0.85) {
			change -= 1;
		}

		// Higher ratings harder to get
		if (player.getRating() >= 85 && change > 0){
			change = Math.max(0, change - 2);
		}

		if (player.getRating() >= 90 && change > 0) {
			change = Math.max(0, change - 1);
		}

		player.updateRating(change);
	}
}



