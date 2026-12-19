package Module1;

public class Rectangle {

	public static void area()
	{
		
		int l = 5;
		int w = 8;
		int a = l*w;
		System.out.print("Area of the Rectangle: ");
		System.out.println(a);
	}
	
	public static void perimeter()
	{
		int s = 2;
		double l = 6.8;
		int w = 5;
		double p = s * l + w;
		System.out.print("Perimeter of the Rectangle: ");
		System.out.println(p);
	}
	
	public static void main(String[] args)
	{
		area();
		perimeter();
		
	}

}
