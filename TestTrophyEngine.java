import java.util.ArrayList;

public class TestTrophyEngine {
    public static void main(String[] args) {
        ArrayList<Club> clubs = ClubDatabase.createClubs();

        TransferEngine engine = new TransferEngine(clubs);
	TrophyEngine trophyEngine = new TrophyEngine();

        Player player = new Player("South America", "ST");
        player.setProfile(new ForwardProfile());

        ArrayList<Club> academyOffers =
            engine.generateAcademyOffers(player);

        System.out.println("ACADEMY OFFERS:");

        for (Club club : academyOffers) {
            System.out.println(club.getName());
        }

        // Automatically select first academy for testing
        player.setCurrentClub(academyOffers.get(0));
        player.setMarketValue(500000);

        while (player.getAge() < 40) {
            int previousRating = player.getRating();

            CareerStats periodStats =
                player.getProfile().generateStats(player);

            player.getProfile().updatePlayerRating(player, periodStats);
            trophyEngine.generateTrophies(player, periodStats);
	    player.getStats().addStats(periodStats);

            player.increaseAge();

            engine.updateMarketValue(player, periodStats);

            System.out.println("\nAge: " + player.getAge());
            System.out.println("Club: " + player.getCurrentClub());

            periodStats.displayPeriodStats(player.getPosition());

            System.out.println("Rating: " + previousRating
                + " -> " + player.getRating());

            System.out.printf("Market Value: EUR %.2f million%n",
                player.getMarketValue() / 1000000);

	    if (!periodStats.getTrophies().isEmpty()){
		    System.out.println("\nTROPHIES AND AWARDS WON:");
		    periodStats.displayTrophies();
	    }

            if (player.getAge() < 40) {
                ArrayList<TransferOffer> offers =
                    engine.generateTransferOffers(player, periodStats);

                System.out.println("\nTRANSFER OFFERS:");

                if (offers.isEmpty()) {
                    System.out.println("No offers received.");
                }

                for (TransferOffer offer : offers) {
                    offer.displayOffer();
                    System.out.println();
                }

                // Automatically accept first offer for testing
                if (!offers.isEmpty()) {
                    TransferOffer selected = offers.get(0);

                    player.setCurrentClub(selected.getOfferingClub());
                    player.setMarketValue(selected.getTransferFee());
		    player.recordTransfer(selected.getTransferFee());

                    System.out.println("Joined " + player.getCurrentClub());
                }
            }
        }

        System.out.println("\nFINAL CAREER STATS");
        player.getStats().displayStats();
        player.displayCareerHistory();

	System.out.println("\nCAREER RECORDS");
	player.displayCareerRecords();

	System.out.println("\nCAREER TROPHIES:");
	player.getStats().displayTrophies();
    }
}


