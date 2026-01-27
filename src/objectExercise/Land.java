package objectExercise;

public class Land extends Property {
	private double landSize;
	
	public Land(String propertyName,String ownerName, String propertyType,int propertyValue,double landSize) {
		super(propertyName,ownerName,propertyType,propertyValue);
		this.landSize = landSize;
	}
	
	public double getLandSize() {
		return this.landSize;
	}
	
	public void setLandSize(double landSize) {
		this.landSize = landSize;
	}
	
	public void greeting() {
		super.greeting();
		System.out.println("広さ" + ":" + this.landSize + "㎡");
		System.out.println("===================================");
	}
}
