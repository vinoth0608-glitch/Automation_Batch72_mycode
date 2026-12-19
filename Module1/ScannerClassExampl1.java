package Module1;
import java.util.Scanner;
import java.lang.Math;

public class ScannerClassExampl1 {
	
	public static void AreaOfCircle(Scanner sc)
	{
		
		  System.out.println("enter the radius of the circle");
		  int r = sc.nextInt();
		  double area = Math.PI*r*r;
		  System.out.println("Area of the circle -->"+area);
	}
	
	static void AreaOfCircumference(Scanner sc)
	{
		
		  System.out.println("enter the radius of the circle");
		  int r = sc.nextInt();
		  double cur = 2*Math.PI*r;
		  System.out.println("Circumference of the circle -->"+cur);
	}

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
	  
		AreaOfCircle(sc);
		AreaOfCircumference(sc);
		sc.close();
		
	}
	  
	}


