package Module1;
import java.util.Scanner;
public class ScannerSquare {
	
	public static void area(Scanner sc)
	{
		System.out.println("Enter the area of the Square: ");
		int a = sc.nextInt();
		int area = a*a;
		System.out.println("Area of a square is --->"+area);
	}
	
	static void perimeter(Scanner sc)
	{
		System.out.println();
		System.out.println("Enter the perimeter of the Square: ");
		int c = sc.nextInt();
		int p = 2*c;
		System.out.println("Perimeter of a Square is---> "+p);
	}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		area(sc);
		perimeter(sc);
		sc.close();
	}

}
