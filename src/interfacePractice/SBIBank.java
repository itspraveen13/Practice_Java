package interfacePractice;

public class SBIBank implements RBI {

	@Override
	public void Adhar() {
		// TODO Auto-generated method stub
		System.out.println("Adhar Card is Added!");
		
	}

	@Override
	public boolean pan() {
		// TODO Auto-generated method stub
		return true;
	}
	
	public void newAccount() {
		System.out.println("New Account Created!");
		System.out.println("UPI Limit : "+ RBI.UPILimit);
	}
	
	

}
