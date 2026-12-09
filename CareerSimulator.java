import java.util.ArrayList;
import java.util.Scanner;

public class CareerSimulator{
	private Scanner input = new Scanner(System.in);
	private ArrayList<Club> clubs;
	private TransferEngine transferEngine;
	private TrophyEngine trophyEngine;
	private Player player;
	private ManagerCareer managerCareer;

	public CareerSimulator(){
		clubs = ClubDatabase.createClubs();
		transferEngine = new TransferEngine(clubs);
		trophyEngine = new TrophyEngine();
	}

	public static void main(String[] args){
		CareerSimulator simulator = new CareerSimulator();
		simulator.start();
	}

	public void start(){
		boolean playing = true;

		while (playing) {
            		System.out.println("\n==============================");
            		System.out.println("           FUTSIM");
            		System.out.println("   Football Career Simulator");
            		System.out.println("==============================");
            		System.out.println("1. Start New Career");
            		System.out.println("2. Exit");

            		int choice = getChoice(1, 2);

            		if (choice == 1) {
                		createPlayer();
                		selectAcademy();
                		progressCareer();

				managerCareer = new ManagerCareer(clubs);
				managerCareer.start(player, input);

                		displayFinalSummary();
            		} else {
                		playing = false;
            		}
        	}

        	System.out.println("Thanks for playing FutSim!");
    	}

	private int getChoice(int min, int max){
		while(true){
			System.out.print("Enter choice: ");

			if (input.hasNextInt()){
				int choice = input.nextInt();
				input.nextLine();

				if (choice >= min && choice <= max){
					return choice;
				}
			} else {
				input.nextLine();
			}

			System.out.println("Invalid choice. Try again.");
		}
	}

	public void createPlayer(){
		String[] continents = {
			"Europe",
			"South America",
			"North America",
			"Africa",
			"Asia",
			"Oceania"
		};

		System.out.println("\nSELECT YOUR CONTINENT");

		for (int i = 0; i < continents.length; i++){
			System.out.println((i + 1) + ". " + continents[i]);
		}

		String continent = continents[getChoice(1, continents.length) - 1];

		String[] positions = {
			"ST", "LW", "RW", "CAM", "CM", "CDM", "CB", "LB", "RB", "GK"
		};

		System.out.println("\nSELECT YOUR POSITION");

		for (int i = 0; i < positions.length; i++) {
			System.out.println((i + 1) + ". " + positions[i]);
		}

		String position = positions[getChoice(1, positions.length) - 1];

		player = new Player(continent, position);

		switch(position){
			case "ST":
			case "LW":
			case "RW":
				player.setProfile(new ForwardProfile());
				break;

			case "CAM":
			case "CM":
			case "CDM":
				player.setProfile(new MidfielderProfile());
				break;

			case "CB":
			case "LB":
			case "RB":
				player.setProfile(new DefenderProfile());
				break;
			case "GK":
				player.setProfile(new GoalkeeperProfile());
				break;
		}
	}

	public void selectAcademy(){
		ArrayList<Club> offers = transferEngine.generateAcademyOffers(player);

		System.out.println("\n==============================");
		System.out.println("        ACADEMY OFFERS");
		System.out.println("==============================");

		for (int i = 0; i < offers.size(); i++){
			Club club = offers.get(i);

			System.out.println((i + 1) + ". " + club.getName());
			System.out.println("   Country: " + club.getCountry());
			System.out.println("   League: " + club.getLeague());
		}

		int choice = getChoice(1, offers.size());

		player.setCurrentClub(offers.get(choice - 1));
		player.setMarketValue(500000);

		System.out.println("\nYou have joined " + player.getCurrentClub().getName() + "!");
		System.out.println("Age: " + player.getAge());
		System.out.println("Position: " + player.getPosition());
		System.out.println("Rating: " + player.getRating());
		System.out.println("Market Value: EUR 0.50 million");
	}

	// main loop
	public void progressCareer(){
	while (player.getAge() < 40){
		System.out.println("\nPress ENTER to simulate two seasons.");
		input.nextLine();

		int previousAge = player.getAge();
		int previousRating = player.getRating();
		double previousValue = player.getMarketValue();

		CareerStats periodStats = player.getProfile().generateStats(player);
		player.getProfile().updatePlayerRating(player, periodStats);

		trophyEngine.generateTrophies(player, periodStats);

		player.getStats().addStats(periodStats);
		player.increaseAge();

		transferEngine.updateMarketValue(player, periodStats);

		displayPeriodReport(periodStats, previousAge, previousRating, previousValue);
			if (player.getAge() < 40){
				handleTransfers(periodStats);
			}
		}

		System.out.println("\n==============================");
		System.out.println("          RETIREMENT");
		System.out.println("==============================");

		System.out.println("You have retired at age " + player.getAge());
		System.out.println("Final Club: " + player.getCurrentClub());
	}

	public void displayPeriodReport(CareerStats periodStats, int previousAge, int previousRating, double previousValue){
		System.out.println("\n==============================");
		System.out.println("         SEASON REPORT");
		System.out.println("==============================");

		System.out.println("Age: " + previousAge + " - " + player.getAge());

		System.out.println("Club: " + player.getCurrentClub());
		System.out.println("Position: " + player.getPosition());

		System.out.println("\nLAST TWO SEASONS:");
		periodStats.displayPeriodStats(player.getPosition());

		int ratingChange = player.getRating() - previousRating;

		System.out.printf("%nRating: %d -> %d (%+d)%n", previousRating, player.getRating(), ratingChange);

		System.out.printf("Market Value: EUR %.2f million%n", player.getMarketValue() / 1000000);

		double valueChange = player.getMarketValue() - previousValue;

		System.out.printf("Value Change: EUR %+.2f million%n", valueChange / 1000000);

		if (!periodStats.getTrophies().isEmpty()) {
			System.out.println("\nTROPHIES AND AWARDS WON:");
			periodStats.displayTrophies();
		}

		System.out.println("\nCAREER TOTALS:");
		player.getStats().displayPeriodStats(player.getPosition());
	}

	public void handleTransfers(CareerStats periodStats){
		ArrayList<TransferOffer> offers = transferEngine.generateTransferOffers(player, periodStats);

		System.out.println("\n==============================");
		System.out.println("        TRANSFER WINDOW");
		System.out.println("==============================");

		if (offers.isEmpty()) {
			System.out.println("No transfer offers received.");
			System.out.println("You will remain at " + player.getCurrentClub());
				return;
		}

		for (int i = 0; i < offers.size(); i++){
			System.out.print((i + 1) + ". ");
			offers.get(i).displayOffer();
			System.out.println();
		}

		System.out.println((offers.size() + 1) + ". Stay at " + player.getCurrentClub());

		int choice = getChoice(1, offers.size() + 1);

		if (choice <= offers.size()){
			TransferOffer selected = offers.get(choice - 1);

			player.setCurrentClub(selected.getOfferingClub());
			player.setMarketValue(selected.getTransferFee());
			player.recordTransfer(selected.getTransferFee());

			System.out.println("\nTRANSFER COMPLETE!");
			System.out.println("You have joined " + player.getCurrentClub());

			System.out.printf("Transfer Fee: EUR %.2f million%n", selected.getTransferFee() / 1000000);
		} else {
			System.out.println("\nYou have decided to stay at " + player.getCurrentClub());
		}
	}

	public void displayFinalSummary(){
		System.out.println("\n==============================");
		System.out.println("      FINAL CAREER SUMMARY");
		System.out.println("==============================");

		System.out.println("Continent: " + player.getContinent());
		System.out.println("Position: " + player.getPosition());
		System.out.println("Retirement Age: " + player.getAge());
		System.out.println("Final Rating: " + player.getRating());

		System.out.println("\nCAREER STATISTICS:");
		player.getStats().displayStats();

		System.out.println("\nCAREER RECORDS:");
		player.displayCareerRecords();

		System.out.println("\nCAREER TROPHIES:");
        	player.getStats().displayTrophies();
		
		System.out.println();
		player.displayCareerHistory();

		System.out.println();
		managerCareer.displaySummary();

		System.out.println("\nPress ENTER to return to the main menu.");
        	input.nextLine();
    	}
}
