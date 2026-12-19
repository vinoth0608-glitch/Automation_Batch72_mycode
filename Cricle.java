package Module1;

public class Cricle {

	public static void area()
	{
		double pi = 3.14;
        double radius = 10.8;
        double area = pi*radius*radius;
        System.out.print("Area of the Cricle: ");
		System.out.println(area);
	}	
	
	public static void circumference()
	{
		int a = 2;
		double pi = 3.14;
		double r = 9.9;
		double c = a*pi*r;
		System.out.print("Circumference of the Cricle: ");
		System.out.println(c);
	}
	
	public static void main(String[] args) 
	{
		area();
		circumference();

	}

}
