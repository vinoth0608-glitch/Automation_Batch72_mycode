package Module1;
import java.util.Scanner;

public class ScannerClassTriangle {
	
	public static void areaoftrinagle(Scanner sc)
	{
		System.out.println("Enter the breath of the trinagle: ");
		int b = sc.nextInt();
		System.out.println("Enter the Heigh of the triangle");
		int h = sc.nextInt();
		double area = 0.5*b*h;
		System.out.println("Area of Triangle is --->"+area);
	}

	static void perimeteroftriangle(Scanner sc)
	{
		System.out.println();
		System.out.println("Enter the value of a : ");
		int a = sc.nextInt();
		System.out.println("Enter the value of b: ");
		int b = sc.nextInt();
		System.out.println("Enter the value of c: ");
		int c = sc.nextInt();
		int perimeter = a+b+c;
		System.out.println("Perimeter of Triangle is --->"+perimeter);
	}
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		areaoftrinagle(sc);
		perimeteroftriangle(sc);
		sc.close();

	}

}
