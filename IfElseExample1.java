package Module1;
import java.util.Scanner;
public class IfElseExample1 {

	public static void main(String[] args) {
	
		for (int i=1;i<=20;i++)
		{
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter your age: ");
			
		     
			int age = sc.nextInt();
		
			if(age>=18)
			{
				System.out.println("Eligible Vote");
				System.out.println();
			}
			else
			{
				System.out.println("Not eligible for Vote");
				System.out.println();
			}
			
		}

	} 

}

