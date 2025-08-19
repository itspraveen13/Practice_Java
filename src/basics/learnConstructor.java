package basics;

public class learnConstructor {
	public learnConstructor() {
		
	}
	int a =10;
	String b="local variable";
	public learnConstructor(int a,String b) {
		this.a=a;
		this.b=b;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		learnConstructor lc= new learnConstructor();
		System.out.println(lc.a);
		learnConstructor lc1= new learnConstructor(20, "Success");
		System.out.println(lc1.a +" "+ lc1.b);

	}

}
