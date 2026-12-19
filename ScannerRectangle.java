package Module1;
import java.util.Scanner;
public class ScannerRectangle {
	
	static void area(Scanner sc) 
	{
		
		System.out.println("Enter the area of the Rectangle: ");
		int a = sc.nextInt();
		System.out.println("Enter the breath of the Rectangle: ");
		int b = sc.nextInt();
		int areaR = a*b;
		System.out.println("Area of the Rectangle is --->"+areaR);
		
	}
	
		static void perimeter(Scanner sc)
		{
			System.out.println();
			System.out.println("Enter the area of the Rectangle: ");
			int a = sc.nextInt();
			System.out.println("Enter the breath of the Rectangle: ");
			int b = sc.nextInt();
			int p = 2*a+b;
			System.out.println("Perimeter of the Rectangle is --->"+p);
		}
	

	public static void main(String[] args) {
		
          Scanner sc = new Scanner(System.in);
          area(sc);
          perimeter(sc);
          sc.close();
		
	}

}
