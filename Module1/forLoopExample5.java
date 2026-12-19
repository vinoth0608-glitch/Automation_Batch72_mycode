package Module1;
import java.util.Scanner;

public class forLoopExample5 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		for(int a=0;a<4;a++) 
		{
			
			System.out.println("Enter your age:");
			int c = sc.nextInt();
			System.out.println("Enter your name: ");
			String s = sc.next();
			
			System.out.println("Age is: "+c);
			System.out.println("Name is: "+s);
			System.out.println();
			
		}
		
		sc.close();
	}

}
