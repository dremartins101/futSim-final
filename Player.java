import java.util.ArrayList;

public class Player {
	private int age;
	private int rating;
	private String continent;
	private String position;
	private double marketValue;
	private double peakMarketValue;
	private int peakRating;
	private double highestTransferFee;
	private double totalTransferFees;
	private Club currentClub;
	private CareerStats stats;
	private PositionProfile profile;
	private ArrayList<Club> careerHistory;

	public Player(String continent, String position){
		this.continent = continent;
		this.position = position;
		age = 16;
		rating = 60;
		marketValue = 0;
		peakMarketValue = 0;
		peakRating = 60;
		highestTransferFee = 0;
		totalTransferFees = 0;
		currentClub = null;
		stats = new CareerStats();
		careerHistory = new ArrayList<Club>();
	}

	public int getAge(){
		return age;
	}

	public String getContinent(){
		return continent;
	}

	public String getPosition(){
		return position;
	}

	public double getMarketValue(){
		return marketValue;
	}

	public Club getCurrentClub(){
		return currentClub;
	}

	public CareerStats getStats(){
		return stats;
	}

	public int getRating() {
		return rating;
	}

	public PositionProfile getProfile(){
		return profile;
	}

	public ArrayList<Club> getCareerHistory(){
		return new ArrayList<Club>(careerHistory);
	}

	public void setMarketValue(double marketValue){
		this.marketValue = marketValue;

		if (marketValue > peakMarketValue) {
			peakMarketValue = marketValue;
		}
	}
	
	public void setProfile(PositionProfile profile){
		this.profile = profile;
	}

	public void updateRating(int change){
		rating += change;

		if (rating > 99){
			rating = 99;
		}
		
		if (rating < 40){
			rating = 40;
		}

		if (rating > peakRating) {
			peakRating = rating;
		}
	}

	public void recordTransfer(double fee){
		totalTransferFees += fee;

		if (fee > highestTransferFee){
			highestTransferFee = fee;
		}
	}

	public int getPeakRating(){
		return peakRating;
	}

	public double getPeakMarketValue(){
		return peakMarketValue;
	}
	
	public double getHighestTransferFee(){
		return highestTransferFee;
	}

	public double getTotalTransferFees(){
		return totalTransferFees;
	}

	public void displayCareerRecords() {
		System.out.println("Peak Rating: " + peakRating);

		System.out.printf("Peak Market Value: EUR %.2f million%n", 
				peakMarketValue / 1000000);
		System.out.printf("Highest Transfer Fee: EUR %.2f million%n",
				highestTransferFee / 1000000);
		System.out.printf("Total Transfer Fees: EUR %.2f million%n",
				totalTransferFees / 1000000);
	}

	public void setCurrentClub(Club club){
		if (club != null && club != currentClub){
			currentClub = club;
			careerHistory.add(club);
		}
	}

	public void increaseAge(){
		age += 2;
	}

	public void displayCareerHistory(){
		System.out.println("Career History:");

		for (int i = 0; i < careerHistory.size(); i++){
			System.out.print(careerHistory.get(i).getName());

			if (i < careerHistory.size() - 1){
				System.out.print(" -> ");
			}
		}
		System.out.println();
	}
}

