package objectExercise;

public class Apartment extends Property{
	private String floorPlan;
	
	public Apartment(String propertyName,String ownerName, String propertyType,int propertyValue,String floorPlan){
		super(propertyName,ownerName,propertyType,propertyValue);
		this.floorPlan = floorPlan;
	}
	
	public String getFloorPlan() {
		return this.floorPlan;
	}
	
	public void setFloorPlan(String floorPlan) {
		this.floorPlan = floorPlan;
	}
	
	public void greeting() {
		super.greeting();
		System.out.println("間取り" + ":" + this.floorPlan + "㎡");
		System.out.println("---------------------------------");
	}
}
