package practice;

public class Car extends Vehicle{
	int seatingCapacity;
	String fuelType;
	Car(int id,String brand,String model,String type,double rent,boolean isAvailable,int seatingCapacity,String fuelType){
		super(id, brand, model, type, rent, isAvailable);
		this.seatingCapacity=seatingCapacity;
		this.fuelType=fuelType;
	}
	void displayCarDetails() {
		super.display();
		System.out.println("Seating Capacity: "+seatingCapacity);
		System.out.println("Fuel Type: "+fuelType);
		System.out.println(" ");
	}
	

	

}
