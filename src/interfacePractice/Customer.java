package interfacePractice;

public class Customer {

	public static void main(String[] args) {

		SBIBank mybank=new SBIBank();//creating object

		mybank.newAccount();
		mybank.Adhar();
		System.out.println("Pan card active ? :" + mybank.pan());
		
		RBI myRBI=new SBIBank();// creating reference object for interface 
		
		RBI.fixedDeposite();
		myRBI.SIP();//static variable or function should be called using class name or interface name


	}

}
