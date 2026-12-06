public class Club {
	private String name;
	private int reputation;
	private int financialStrength;
	private int trophyPotential;
	private String country;
	private String league;

	public Club(String name, String country, String league, int reputation, int financialStrength, int trophyPotential){
		this.name = name;
		this.country = country;
		this.league = league;
		this.reputation = reputation;
		this.financialStrength = financialStrength;
		this.trophyPotential = trophyPotential;
	}

	public String getName() {
		return name;
	}

	public String getCountry() {
		return country;
	} 

	public String getLeague(){
		return league;
	}

	public int getReputation(){
		return reputation;
	}

	public int getFinancialStrength(){
		return financialStrength;
	}

	public int getTrophyPotential(){
		return trophyPotential;
	}

	public String toString() {
		return name;
	}
} // end 
