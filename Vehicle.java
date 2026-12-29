package practice;

public class Vehicle {
	
	private int id;
	private String brand;
	private String model;
	private String type;
	private double rent;
	private boolean isAvailable;
	
	Vehicle(){
		id=0;
		brand="unknown";
		model="unknown";
		type="unknown";
		rent=0.0;
		isAvailable=false;
		
	}
	Vehicle(int id,String brand,String model,String type,double rent,boolean isAvailable){
		this.id=id;
		this.brand=brand;
		this.model=model;
		this.type=type;
		this.rent=rent;
		this.isAvailable=isAvailable;
	}
	public int getVehicleId(){
        return id;
    }
    public void setVehicleId(int id){
        if(id >0){
            this.id=id;
        } 
        else{
            System.out.println("Invalid Vehicle ID");
        }
    }
    
    public String getBrand(){
        return brand;
    }
    public void setBrand(String brand){
        if(brand !=null && !brand.trim().isEmpty()){
            this.brand=brand;
        } 
        else{
            System.out.println("Invalid Brand");
        }
    }
    
    public String getModel(){
        return model;
    }
    public void setModel(String model){
        if(model != null && !model.trim().isEmpty()){
            this.model = model;
        } 
        else{
            System.out.println("Invalid Model");
        }
    }
    
    public String getVehicleType(){
        return type;
    }
    public void setVehicleType(String type){
        if(type != null &&
            (type.equals("Car") ||
             type.equals("Bike"))){

            this.type = type;
        } 
        else{
            System.out.println("Invalid Vehicle Type");
        }
    }
    
	public double getRentalPrice() {
		return rent;
		
	}
	public void setRentalPrice(double rent){
		if(rent>0){
            this.rent=rent;
        } 
		else{
            System.out.println("Invalid Rental Price");
        }
	}
	
	public boolean getIsAvailable(){
        return isAvailable;
    }

    public void setIsAvailable(boolean isAvailable){
        this.isAvailable = isAvailable;
    }
	
	void display() {
		System.out.println("Id: "+id);
		System.out.println("Brand: "+brand);
		System.out.println("Model: "+model);
		System.out.println("Type: "+type);
		System.out.println("Rent: "+rent);
		System.out.println("Available: "+isAvailable);
			
	}
	
	public void checkAvailability() {
		if(isAvailable) {
			System.out.println("Available");
		}
		else{
			System.out.println("Not Available");
		}

	}
	public void updateAvailability(boolean status) {
        isAvailable=status;
        System.out.println("Availability Updated");
    }
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vehicle[] vehicles = new Vehicle[3];
		vehicles[0] = new Vehicle(101,"Toyota","Innova","Car",2000,true);
		vehicles[1] = new Vehicle(102,"Honda","Activa","Bike",500,true);
		vehicles[2] = new Vehicle(103,"Hyundai","Creta","Car",1800,false);
	    
		for(int i=0;i<vehicles.length;i++) {
            vehicles[i].display();
        }
		vehicles[0].checkAvailability();
        vehicles[2].checkAvailability();
        
        vehicles[2].updateAvailability(true);
        
        System.out.println("Updated status: "+vehicles[2].getIsAvailable());
        
        
        vehicles[0].getRentalPrice();
        System.out.println("Old Rental Price: "+ vehicles[0].getRentalPrice());
        vehicles[0].setRentalPrice(2500);
        System.out.println("New Rental Price: "+ vehicles[0].getRentalPrice());
	        


	}

}
