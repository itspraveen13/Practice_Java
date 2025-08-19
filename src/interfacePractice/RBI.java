package interfacePractice;

public interface RBI {

	void Adhar();
	boolean pan(); //method body should be create in the class

	int UPILimit = 10000; //static final variable
	
	//there are 2 ways to provide body for the method in interface > using static and default
	static void fixedDeposite() {
		System.out.println("Fixed Deposit added : Rs.2000000");
	}
	default void SIP() {
		System.out.println("Fixed Deposit added : Rs.5000000");

	}


}
