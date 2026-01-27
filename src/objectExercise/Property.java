package objectExercise;

public class Property {
	private String propertyName;
	private String ownerName;
	private String propertyType;
	private int propertyValue;
	
	Property(String propertyName,String ownerName, String propertyType,int propertyValue){
		this.propertyName = propertyName;
		this.ownerName = ownerName;
		this.propertyType = propertyType;
		this.propertyValue = propertyValue;
	}
	
	public String getPropertyName() {
		return this.propertyName;
	}
	
	public String getOwnerName() {
		return this.ownerName;
	}
	
	public String getPropertyType()
	{
		return this.propertyType;
	}
	
	public int getPropertyValue()
	{
		return this.propertyValue;
	}
	
	public void setPropertyName(String propertyName) {
		this.propertyName = propertyName;
	}
	
	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}
	
	public void setPropertyType(String propertyType) {
		this.propertyType = propertyType;
	}
	
	public void setPropertyValue(int propertyValue) {
		this.propertyValue = propertyValue;
	}
	
	public void greeting() {
		System.out.println("===================================");
		System.out.println("物件名" + ":" +this.propertyName);
		System.out.println("物件所有者名" + ":" + this.ownerName);
		System.out.println("物件種別" + ":" + this.propertyType);
		System.out.println("物件価格" + ":" + this.propertyValue + "円");
	}
}
