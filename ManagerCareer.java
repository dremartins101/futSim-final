import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class ManagerCareer {
    private Club selectedClub;
    private CareerStats managerStats;
    private Random random = new Random();
    private ArrayList<Club> clubs;
    private TrophyEngine trophyEngine;

    public ManagerCareer(ArrayList<Club> clubs) {
        this.clubs = clubs;
        managerStats = new CareerStats();
        trophyEngine = new TrophyEngine();
    }

    public Club getSelectedClub() {
        return selectedClub;
    }

    public CareerStats getManagerStats() {
        return managerStats;
    }

    public ArrayList<Club> generateOffers(Player player) {
        ArrayList<Club> pool = new ArrayList<Club>();
        ArrayList<Club> offers = new ArrayList<Club>();

        for (Club club : clubs) {
            if (club != player.getCurrentClub()) {
                int difference = club.getReputation()
                               - player.getPeakRating();

                int weight = Math.max(1, 30 - Math.abs(difference));

                // Elite clubs are harder to manage
                if (difference > 10) {
                    weight = Math.max(1, weight / 3);
                }

                // Former clubs are more likely to hire you
                if (player.getCareerHistory().contains(club)) {
                    weight *= 2;
                }

                for (int i = 0; i < weight; i++) {
                    pool.add(club);
                }
            }
        }

        for (int i = 0; i < 2 && !pool.isEmpty(); i++) {
            Club selected = pool.get(random.nextInt(pool.size()));

            offers.add(selected);
            pool.removeIf(club -> club == selected);
        }

        return offers;
    }

    public void selectClub(Club club) {
        selectedClub = club;
    }

    public void simulateSeasons() {
        for (int i = 0; i < 2; i++) {
            trophyEngine.generateClubTrophies(selectedClub, managerStats);
        }
    }

    public void start(Player player, Scanner input) {
        ArrayList<Club> offers = generateOffers(player);

        // Add final playing club as guaranteed option
        offers.add(player.getCurrentClub());

        System.out.println("\n==============================");
        System.out.println("      MANAGERIAL OFFERS");
        System.out.println("==============================");

        System.out.println("Your playing career has ended.");
        System.out.println("It's time to become a manager!\n");

        for (int i = 0; i < offers.size(); i++) {
            System.out.println((i + 1) + ". " + offers.get(i).getName());
            System.out.println("   League: " + offers.get(i).getLeague());

            if (offers.get(i) == player.getCurrentClub()) {
                System.out.println("   Final playing club");
            }
        }

        int choice;

        while (true) {
            System.out.print("Enter choice: ");

            if (input.hasNextInt()) {
                choice = input.nextInt();
                input.nextLine();

                if (choice >= 1 && choice <= offers.size()) {
                    break;
                }
            } else {
                input.nextLine();
            }

            System.out.println("Invalid choice. Try again.");
        }

        selectClub(offers.get(choice - 1));

        System.out.println("\nYou are now the manager of "
                           + selectedClub.getName() + "!");

        System.out.println("\nPress ENTER to simulate two managerial seasons.");
        input.nextLine();

        simulateSeasons();

        displaySummary();
    }

    public void displaySummary() {
        System.out.println("\nMANAGERIAL CAREER:");
        System.out.println("Club: " + selectedClub.getName());
        System.out.println("Seasons Managed: 2");

        System.out.println("\nMANAGERIAL TROPHIES:");
        managerStats.displayTrophies();
    }
}

