public class g1 {

	double propertyValue;
	
	public g1(String propertyAddress, double propertyValue, String propertyType, double downPayment) {
		
		this.propertyValue = propertyValue;
		
	}
	
	public void displayPropertyDetails() {
	
		System.out.println("Property Value : "+propertyValue);
		
	}
}