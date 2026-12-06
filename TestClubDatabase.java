import java.util.ArrayList;

public class TestClubDatabase {
    public static void main(String[] args) {
        ArrayList<Club> clubs = ClubDatabase.createClubs();

        System.out.println("Total clubs: " + clubs.size());

        for (Club club : clubs) {
            System.out.println(club.getName() + " - " + club.getLeague());
        }
    }
}
