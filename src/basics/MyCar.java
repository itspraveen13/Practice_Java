package basics;

public class MyCar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		car c =new car();
		System.err.println("Car Model: "+c.carModel+ "  Car Number :" + c.carNumber);
		c.engin();
		System.out.println(c.ignition());

	}

}
