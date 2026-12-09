import java.util.Random;

public class TrophyEngine{
	private Random random = new Random();

	private boolean chance(double probability){
		return random.nextDouble() < probability;
	}

	public String getLeagueTrophy(Club club){
		if (club.getLeague().equals("MLS")){
			return "MLS Cup";
		}
		
			return club.getLeague();
	}

	public String getDomesticCup(Club club){
		String league = club.getLeague();

		switch(league){
			case "Premier League":
				return "FA Cup";
			case "La Liga":
				return "Copa del Rey";
			case "Serie A":
				return "Coppa Italia";
			case "Bundesliga":
				return "DFB-Pokal";
			case "Ligue 1":
				return "Coupe de France";
			case "Primeira Liga":
				return "Taca de Portugal";
			case "Eredivisie":
				return "KNVB Cup";
			case "Brasileirao":
				return "Copa do Brasil";
			case "Primera Division":
				return "Copa Argentina";
			case "MLS":
				return "US Open Cup";
			case "Saudi Pro League":
				return "King's Cup";
			default:
				return "";
			}
		}
		public String getContinentalTrophy(Club club){
			String country = club.getCountry();

			if (country.equals("Brazil") || country.equals("Argentina")){
				return "Copa Libertadores";
			} else if (country.equals("USA") || country.equals("Mexico")){
				return "CONCACAF Champions Cup";
			} else if (country.equals("Saudi Arabia")){
				return "AFC Champions League Elite";
			} else {
				return "UEFA Champions League";
			}
		}

		public void generateClubTrophies(Club club, CareerStats stats){
			double potential = club.getTrophyPotential() / 100.0;
			double reputation = club.getReputation() / 100.0;

			double leagueChance = Math.pow(potential, 3) * 0.45;
			double cupChance = Math.pow(potential, 2) * 0.25;

			double continentalChance = Math.pow(potential, 3) * Math.pow(reputation, 2) * 0.15;

			if(chance(leagueChance)){
				stats.addTrophy(getLeagueTrophy(club));
			}

			String cup = getDomesticCup(club);

			if(!cup.equals("") && chance(cupChance)){
				stats.addTrophy(cup);
			}

			if (chance(continentalChance)){
				stats.addTrophy(getContinentalTrophy(club));
			}
		}

		private void generateWorldCup(Player player, CareerStats stats){
			double probability;

			switch (player.getContinent()){
				case "Europe":
					probability = 0.12;
					break;
				case "South America":
					probability = 0.12;
					break;
				case "Africa":
					probability = 0.03;
					break;
				case "North America":
					probability = 0.025;
					break;
				case "Asia":
					probability = 0.015;
					break;
				default:
					probability = 0.005;
				}

			double ratingMultiplier = Math.pow(player.getRating() / 90.0, 4);
			probability *= ratingMultiplier;

			if (player.getAge() < 20){
				probability *= 0.3;
			}

			if (chance(probability)){
				stats.addTrophy("FIFA World Cup");
			}
		}

		private void generateIndividualAwards(Player player, CareerStats stats){
			double performance = player.getProfile().evaluatePerformance(stats, player.getPosition());

			double reputation = player.getCurrentClub().getReputation() / 100.0;

			double rating = player.getRating() / 100.0;

			// Ballon d'or
			if (performance >= 1.4 && stats.getAppearances() >= 50){
				double ballonChance = (performance - 1.3)
					* Math.pow(rating, 2)
					* Math.pow(reputation, 2)
					* 0.35;
				ballonChance = Math.min(0.50, ballonChance);

				if (chance(ballonChance)){
					stats.addTrophy("Ballon d'Or");
				}
			}

			// Golden boot
			if (stats.getAppearances() > 0){
				double goalsPerGame = (double) stats.getGoals() / stats.getAppearances();

				if (goalsPerGame >= 0.55 && stats.getAppearances() >= 50){
					double goldenBootChance = (goalsPerGame - 0.4) * 0.8;

					goldenBootChance = Math.min(0.75, goldenBootChance);

					if (chance(goldenBootChance)){
						stats.addTrophy(player.getCurrentClub().getLeague() + " Golden Boot");
					}
				}
			}
		}
	
	public void generateTrophies(Player player, CareerStats stats){
		for (int i =0; i < 2; i++){
			generateClubTrophies(player.getCurrentClub(), stats);
			generateIndividualAwards(player, stats);
		}

		if (player.getAge() % 4 == 0){
			generateWorldCup(player, stats);
		}
	}
} // end

			
			


