import java.util.ArrayList;

public class CareerStats {
	private int appearances;
	private int goals;
	private int assists;
	private int cleanSheets;
	private int yellowCards;
	private int redCards;
	private ArrayList<String> trophies;

	public CareerStats(){
		appearances = 0;
		goals = 0;
		assists = 0;
		cleanSheets = 0;
		yellowCards = 0;
		redCards = 0;
		trophies = new ArrayList<String>();
	}

	public int getAppearances() {
		return appearances;
	}

	public int getGoals(){
		return goals;
	}

	public int getAssists(){
		return assists;
	}

	public int getCleanSheets(){
		return cleanSheets;
	}

	public int getYellowCards(){
		return yellowCards;
	}

	public int getRedCards() {
		return redCards;
	}

	public void setAppearances(int appearances) {
		this.appearances = appearances;
	}

	public void setGoals(int goals) {
		this.goals = goals;
	}

	public void setAssists(int assists){
		this.assists = assists;
	}

	public void setCleanSheets(int cleanSheets){
		this.cleanSheets = cleanSheets;
	}

	public void setYellowCards(int yellowCards){
		this.yellowCards = yellowCards;
	}

	public void setRedCards(int redCards){
		this.redCards = redCards;
	}

	public ArrayList<String> getTrophies(){
		return new ArrayList<String>(trophies);
	}

	public void addTrophy(String trophy){
		trophies.add(trophy);
	}

	public void addStats(CareerStats periodStats){
		appearances += periodStats.getAppearances();
		goals += periodStats.getGoals();
		assists += periodStats.getAssists();
		cleanSheets += periodStats.getCleanSheets();
		yellowCards += periodStats.getYellowCards();
		redCards += periodStats.getRedCards();

		trophies.addAll(periodStats.getTrophies());
	}

	public void displayBasicStats(){
		System.out.println("Appearances: " + appearances);
		System.out.println("Goals: " + goals);
		System.out.println("Assists: " + assists);
	}

	public void displayPeriodStats(String position) {
		displayBasicStats();

		if (position.equals("GK") || position.equals("CB") || position.equals("LB") || position.equals("RB") || position.equals("CDM")){
		System.out.println("Clean sheets: " + cleanSheets);
		}
	}	

	public void displayStats(){
		displayBasicStats();
		System.out.println("Clean Sheets: " + cleanSheets);
		System.out.println("Yellow Cards: " + yellowCards);
		System.out.println("Red Cards: " + redCards);
	}

	public void displayTrophies() {
		ArrayList<String> displayed = new ArrayList<String>();

		if (trophies.isEmpty()) {
			System.out.println("No trophies won.");
		}

		for (String trophy : trophies){
			if (!displayed.contains(trophy)){
				int count = 0;

				for (String t : trophies){
					if (t.equals(trophy)) {
						count++;
					}
				}

				System.out.println(trophy + " x" + count);
				displayed.add(trophy);
			}
		}
	}
}
