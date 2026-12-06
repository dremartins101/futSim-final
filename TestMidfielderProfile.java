public class TestMidfielderProfile {
    public static void main(String[] args) {

        Player player = new Player("South America", "CDM");

        Club club = new Club("Crystal Palace", "England",
                            "Premier League", 65, 72, 35);

        player.setCurrentClub(club);
        player.setProfile(new MidfielderProfile());

        while (player.getAge() < 40) {
            int oldRating = player.getRating();

            CareerStats periodStats =
                player.getProfile().generateStats(player);

            player.getProfile().updatePlayerRating(player, periodStats);
            player.getStats().addStats(periodStats);

            System.out.println("\nAge: " + player.getAge()
                               + " - " + (player.getAge() + 2));

            periodStats.displayBasicStats();

            System.out.println("Rating: " + oldRating
                               + " -> " + player.getRating());

            player.increaseAge();
        }

        System.out.println("\nFINAL CAREER STATS");
        player.getStats().displayStats();
    }
}


