public class TransferOffer{
	private Club offeringClub;
	private double transferFee;

	public TransferOffer(Club offeringClub, double transferFee){
		this.offeringClub = offeringClub;
		this.transferFee = transferFee;
	}

	public Club getOfferingClub(){
		return offeringClub;
	}

	public double getTransferFee(){
		return transferFee;
	}

	public void displayOffer(){
		System.out.println(offeringClub.getName());
		System.out.println("League: " + offeringClub.getLeague());
		System.out.printf("Transfer Fee: EUR %.2f million %n", 
				transferFee / 1000000);
	}
}
