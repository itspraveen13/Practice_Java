package tryAndCatch;

import java.util.Scanner;

public class TryAndCatch {

	public static void main(String[] args) {
		
		System.out.print("Enter input : ");

		Scanner sc=new Scanner(System.in);
		
		try {
			int num =sc.nextInt();
			int a = num % 0;
			System.out.println(a);
		} catch (ArithmeticException e) {
			System.err.println("Divisible by 0 not possible!");	
			System.err.println(e);
			e.printStackTrace();
		} catch (Exception e) {
			System.err.println("Unknown exception!");
		} finally {
			sc.close();
		}
		
		System.out.println("Completed!");
	}

}
