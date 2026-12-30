package practice;

public class Bike extends Vehicle {
	int engineCapacity;
	String bikeType;
	Bike(int id,String brand,String model,String type,double rent,boolean isAvailable,int engineCapacity,String bikeType){
		super(id, brand, model, type, rent, isAvailable);
		this.engineCapacity=engineCapacity;
		this.bikeType=bikeType;
		
	}
	void displayBikeDetails() {
		super.display();
		System.out.println("Engine Capacity: "+engineCapacity);
		System.out.println("Bike Type: "+bikeType);
		System.out.println(" ");
	}

}
