package inheritancePractice;

public class car extends Vehicles{
	public static void main(String[] args) {
		Vehicles mycar = new Vehicles();
		mycar.color="red";
		mycar.RegisteredNumber="TN32BA2002";
		mycar.Type="Petrol";
		Vehicles.Wheels(4);
		mycar.VehicleDetails();
		String carmodel=mycar.Model("BMW M4");
		System.out.println("Car Model : "+carmodel );

	}
}
