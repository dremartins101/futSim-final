import java.util.Random;

public abstract class PositionProfile {

    protected Random random = new Random();

    public abstract CareerStats generateStats(Player player);

    public abstract double evaluatePerformance(CareerStats stats,
                                               String position);

    protected int randomRange(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }

    protected int generateAppearances(Player player) {
        int injuryChance = randomRange(1, 100);

        // Major injury
        if (injuryChance <= 5) {
            return randomRange(10, 34);
        }

        // Minor injury
        else if (injuryChance <= 15) {
            return randomRange(35, 59);
        }

        // Young players
        else if (player.getAge() < 20) {
            return randomRange(40, 80);
        }

        // Regular appearances
        else {
            return randomRange(60, 100);
        }
    }

    protected double getRatingMultiplier(Player player) {
        return player.getRating() / 75.0;
    }

    protected double getClubMultiplier(Player player) {
        double reputation = player.getCurrentClub().getReputation();

        double teammateBonus = 0.8 + reputation / 250.0;
        double competitionDifficulty = 0.7 + reputation / 250.0;

        return teammateBonus / competitionDifficulty;
    }

    public void updatePlayerRating(Player player, CareerStats stats) {
        double performance =
            evaluatePerformance(stats, player.getPosition());

        int age = player.getAge();
        int change = 0;

        // Natural development and aging
        if (age < 22) {
            change = randomRange(1, 6);
        } else if (age < 26) {
            change = randomRange(0, 5);
        } else if (age < 30) {
            change = randomRange(-1, 3);
        } else if (age < 34) {
            change = randomRange(-3, 0);
        } else if (age < 38) {
            change = randomRange(-5, -2);
        } else {
            change = randomRange(-7, -4);
        }

        // Performance-based development
        if (performance >= 1.6) {
            change += 4;
        } else if (performance >= 1.3) {
            change += 3;
        } else if (performance >= 1.0) {
            change += 1;
        } else if (performance < 0.6) {
            change -= 4;
        } else if (performance < 0.85) {
            change -= 2;
        }

        // Exceptional breakout period
        if (age < 26 && performance >= 1.2) {
            if (randomRange(1, 100) <= 10) {
                change += randomRange(2, 4);
            }
        }

        // Higher ratings become harder to improve
        if (player.getRating() >= 85 && change > 0) {
            change = Math.max(0, change - 2);
        }

        if (player.getRating() >= 90 && change > 0) {
            change = Math.max(0, change - 2);
        }

        player.updateRating(change);
    }
}


