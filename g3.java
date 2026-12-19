public class g3 {

	
	String propertyType;
	double downPayment;

	public g3(String propertyAddress, double propertyValue, String propertyType, double downPayment) {
		
		this.propertyType = propertyType;
		this.downPayment = downPayment;

	}
	
	public void displayPropertyDetails() {
		
		System.out.println("Property Type : "+propertyType+"Down Payment : "+downPayment);
		System.out.println("Down Payment : "+downPayment);
	}
}