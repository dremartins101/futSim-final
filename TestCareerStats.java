
public class TestCareerStats {
    public static void main(String[] args) {
        CareerStats career = new CareerStats();

        CareerStats period1 = new CareerStats();
        period1.setAppearances(80);
        period1.setGoals(35);
        period1.setAssists(20);
        period1.addTrophy("FA Cup");

        CareerStats period2 = new CareerStats();
        period2.setAppearances(90);
        period2.setGoals(50);
        period2.setAssists(25);
        period2.addTrophy("FA Cup");
        period2.addTrophy("Premier League");
        period2.addTrophy("Ballon d'Or");

        career.addStats(period1);
        career.addStats(period2);

        System.out.println("Career Statistics:");
        career.displayStats();

        System.out.println("\nCareer Trophies:");
        career.displayTrophies();
    }
}

