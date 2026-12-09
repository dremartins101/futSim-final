
import java.util.ArrayList;

public class TestBalancing {

    public static void main(String[] args) {
        String[] positions = {
            "ST", "LW", "RW",
            "CAM", "CM", "CDM",
            "CB", "LB", "RB", "GK"
        };

        int simulations = 1000;

        ArrayList<Club> clubs = ClubDatabase.createClubs();

        TransferEngine transferEngine = new TransferEngine(clubs);
        TrophyEngine trophyEngine = new TrophyEngine();

        for (String position : positions) {

            int totalPeakRating = 0;
            int totalFinalRating = 0;
            int highestRating = 0;

            int below70 = 0;
            int rating70 = 0;
            int rating80 = 0;
            int rating85 = 0;
            int rating90 = 0;
            int rating95 = 0;

            int totalAppearances = 0;
            int totalGoals = 0;
            int totalAssists = 0;
            int totalCleanSheets = 0;
            int totalTrophies = 0;

            int totalBallonDors = 0;
            int totalWorldCups = 0;

            double totalPeakValue = 0;

            for (int i = 0; i < simulations; i++) {

                Player player = new Player("South America", position);

                switch (position) {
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

                ArrayList<Club> academyOffers =
                    transferEngine.generateAcademyOffers(player);

                player.setCurrentClub(academyOffers.get(0));
                player.setMarketValue(500000);

                while (player.getAge() < 40) {

                    CareerStats periodStats =
                        player.getProfile().generateStats(player);

                    player.getProfile().updatePlayerRating(
                        player, periodStats);

                    trophyEngine.generateTrophies(player, periodStats);

                    player.getStats().addStats(periodStats);

                    player.increaseAge();

                    transferEngine.updateMarketValue(player, periodStats);

                    if (player.getAge() < 40) {

                        ArrayList<TransferOffer> offers =
                            transferEngine.generateTransferOffers(
                                player, periodStats);

                        // Automatically accept first available offer
                        if (!offers.isEmpty()) {
                            TransferOffer selected = offers.get(0);

                            player.setCurrentClub(
                                selected.getOfferingClub());

                            player.setMarketValue(
                                selected.getTransferFee());

                            player.recordTransfer(
                                selected.getTransferFee());
                        }
                    }
                }

                int peak = player.getPeakRating();

                totalPeakRating += peak;
                totalFinalRating += player.getRating();

                highestRating = Math.max(highestRating, peak);

                // Rating distribution
                if (peak >= 95) {
                    rating95++;
                } else if (peak >= 90) {
                    rating90++;
                } else if (peak >= 85) {
                    rating85++;
                } else if (peak >= 80) {
                    rating80++;
                } else if (peak >= 70) {
                    rating70++;
                } else {
                    below70++;
                }

                CareerStats stats = player.getStats();

                totalAppearances += stats.getAppearances();
                totalGoals += stats.getGoals();
                totalAssists += stats.getAssists();
                totalCleanSheets += stats.getCleanSheets();

                totalPeakValue += player.getPeakMarketValue();

                totalTrophies += stats.getTrophies().size();

                for (String trophy : stats.getTrophies()) {
                    if (trophy.equals("Ballon d'Or")) {
                        totalBallonDors++;
                    }

                    if (trophy.equals("FIFA World Cup")) {
                        totalWorldCups++;
                    }
                }
            }

            System.out.println("\n==============================");
            System.out.println("POSITION: " + position);
            System.out.println("==============================");

            System.out.println("Careers simulated: " + simulations);

            System.out.printf("Average Peak Rating: %.2f%n",
                (double) totalPeakRating / simulations);

            System.out.printf("Average Final Rating: %.2f%n",
                (double) totalFinalRating / simulations);

            System.out.println("Highest Rating: " + highestRating);

            System.out.println("\nRATING DISTRIBUTION:");

            printPercentage("Below 70", below70, simulations);
            printPercentage("70-79", rating70, simulations);
            printPercentage("80-84", rating80, simulations);
            printPercentage("85-89", rating85, simulations);
            printPercentage("90-94", rating90, simulations);
            printPercentage("95-99", rating95, simulations);

            System.out.println("\nAVERAGE CAREER STATISTICS:");

            System.out.printf("Appearances: %.2f%n",
                (double) totalAppearances / simulations);

            System.out.printf("Goals: %.2f%n",
                (double) totalGoals / simulations);

            System.out.printf("Assists: %.2f%n",
                (double) totalAssists / simulations);

            System.out.printf("Clean Sheets: %.2f%n",
                (double) totalCleanSheets / simulations);

            System.out.printf("Clean Sheet Rate: %.2f%%%n",
                (double) totalCleanSheets / totalAppearances * 100);

            System.out.printf("Peak Market Value: EUR %.2f million%n",
                totalPeakValue / simulations / 1000000);

            System.out.printf("Average Trophies and Awards: %.2f%n",
                (double) totalTrophies / simulations);

            System.out.println("Total Ballon d'Ors: " + totalBallonDors);
            System.out.println("Total World Cups: " + totalWorldCups);
        }
    }

    public static void printPercentage(String label, int count,
                                       int simulations) {

        double percentage = (double) count / simulations * 100;

        System.out.printf("%s: %.2f%% (%d careers)%n",
                          label, percentage, count);
    }
}

