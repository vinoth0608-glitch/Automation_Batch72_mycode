package Module1;

import java.util.Scanner;

public class ScannerClassProg {

	public static void main(String[] args) {
		
		Scanner s1 = new Scanner(System.in);
		
		//int OTP = s1.nextInt(); 
		System.out.println("Enter a value of A: ");
		int a = s1.nextInt();
		System.out.println("Enter a value of B: ");
		int b = s1.nextInt();
		
		int sum = a+b;
		System.out.println("Result: ");
		System.out.println(sum);
		s1.close();
	}

}
