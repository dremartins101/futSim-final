import java.util.ArrayList;
import java.util.Random;

public class TransferEngine{
	private Random random = new Random(); 
	private ArrayList<Club> clubs;

	public TransferEngine(ArrayList<Club> clubs){
		this.clubs = clubs;
	}

	public String getContinent(Club club){
		String country = club.getCountry(); 
		if (country.equals("Brazil") || country.equals("Argentina")){
			return "South America";
		} else if (country.equals("USA") || country.equals("Mexico")){
			return "North America";
		} else if (country.equals("Saudi Arabia")){
			return "Asia";
		} else {
			return "Europe";
		}
	}

	public ArrayList<Club> generateAcademyOffers(Player player){
		ArrayList<Club> pool = new ArrayList<Club>();

		for (Club club : clubs){
			int weight = 101 - club.getReputation();

			if (getContinent(club).equals(player.getContinent())){
				weight *= 3;
			}

			for (int i = 0; i < weight; i++){
				pool.add(club);
			}
		}

		ArrayList<Club> offers = new ArrayList<Club>();

		Club first = pool.get(random.nextInt(pool.size()));
		offers.add(first);

		pool.removeIf(club -> club == first);

		Club second = pool.get(random.nextInt(pool.size()));
		offers.add(second);

		return offers;
	}

	public void updateMarketValue(Player player, CareerStats stats){
		int rating = player.getRating();
		int age = player.getAge();

		double performance = player.getProfile().evaluatePerformance(stats, player.getPosition());

		double value = 500000 * Math.pow(1.18, rating - 60);

		if (age < 22){
			value *= 1.2;
		} else if (age <28) {
			value *= 1.4;
		} else if (age < 32){
			value *= 1.2;
		} else if (age < 34) {
			value *= 1.0;
		} else if (age < 36){
			value *= 0.85;
		} else if (age < 38){
			value *= 0.70;
		} else {
			value *= 0.2;
		}

		value *= Math.max(0.7, Math.min(performance, 1.5));

		value = Math.max(100000, value);
		value = Math.min(250000000, value);

		player.setMarketValue(value);
	}

	private int calculateClubWeight(Player player, Club club){
		int rating = player.getRating();
		int age = player.getAge();
		int reputation = club.getReputation();

		int difference = reputation - rating;

		int weight = Math.max(1, 30 - Math.abs(difference));

		if (difference > 10) {
			weight /= 3;
		}

		if (difference > 20){
			weight = 1;
		}
		if (age >= 34){
			String continent = getContinent(club);

			if (continent.equals("North America") || continent.equals("South America") || continent.equals("Asia")){
				weight *= 2;
			}

			ArrayList<Club> history = player.getCareerHistory();

			if (history.contains(club) && difference <= 10){
				weight *= 3;

				if (history.indexOf(club) < 2){
					weight *= 2;
				}
			}

			if (difference > 10){
				weight = Math.max(1, weight / 4);
			}
		}

		return Math.max(1, weight);
	}

	private double calculateTransferFee(Player player, Club club){
		double value = player.getMarketValue();

		double financialMultiplier = 0.6 + club.getFinancialStrength() / 150.0;

		double variation = (80 + random.nextInt(41)) / 100.0;

		double fee = value * financialMultiplier * variation;

		fee = Math.min(250000000, fee);

		fee = Math.round(fee / 100000) * 100000;

		return Math.max(100000, fee);
	}

	public ArrayList<TransferOffer> generateTransferOffers(Player player, CareerStats stats){
		ArrayList<TransferOffer> offers = new ArrayList<TransferOffer>();

		double performance = player.getProfile().evaluatePerformance(stats, player.getPosition());

		int chance = 45 + (int) ((performance - 1.0) * 30);

		if (player.getAge() >= 36){
			chance -= 15;
		}

		chance = Math.max(15, Math.min(90, chance));

		int numberOfOffers = 0;

		for (int i = 0; i < 2; i++){
			if (random.nextInt(100) < chance){
				numberOfOffers++;
			}
		}

		ArrayList<Club> pool = new ArrayList<Club>();

		for (Club club : clubs){
			if (club != player.getCurrentClub()) {
				int weight = calculateClubWeight(player, club);

				for (int i = 0; i < weight; i++){
					pool.add(club);
				}
			}
		}

		for (int i = 0; i < numberOfOffers; i++){
			if (pool.isEmpty()){
				break;
			}

			Club selected = pool.get(random.nextInt(pool.size()));

			double fee = calculateTransferFee(player, selected);

			offers.add(new TransferOffer(selected, fee));

			pool.removeIf(club -> club == selected);
		}

		return offers;
	}
}
