package Module1;

public class Area_CircumOfTriange {
	
	public static void perimeter()
	{
		int a = 8;
		int b = 8;
		int c = 8;
		int p = a+b+c;
		System.out.print("perimeter of the Triangle: ");
		System.out.println(p);
	}
	
	public static void area()
	{
		//Area = 1/2*base*height
		double a = 0.5;
		double b = 6.3;
		double h = 6.4;
		double area = a*b*h;
		System.out.print("Area of the Triangle: ");
		System.out.println(area);
	}

	public static void main(String[] args) 
	{
		perimeter();
		area();	

	}

}
