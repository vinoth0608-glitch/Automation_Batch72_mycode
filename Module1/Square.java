package Module1;

public class Square {
	
	public static void area()
	{
		int a = 4;
		double b = 5.6;
		double area = a*b;
		System.out.print("Area of the Square: ");
		System.out.println(area);
	}
	
	public static void perimeter()
	{
		int a = 4;
		int b = 6;
		int p = a*b;
		System.out.print("Perimeter of the Square: ");
		System.out.println(p);
	}
	
	public static void main(String[] args) 
	{
		area();
		perimeter();
	}
	
	
}


