package inheritancePractice;

public class Vehicles {
	
	String Type;
	String RegisteredNumber;
	String color;
	
	public static void Wheels(int wheels) {
		System.out.println("No.of Wheels : "+ wheels);
	}
	
	public void VehicleDetails() {
		System.out.println("Vehicle Type : "+ Type);
		System.out.println("Registration Number : "+ RegisteredNumber);
		System.out.println("Color : "+ color);

	}
	
	public String Model(String model) {
		return model;
	}

}
