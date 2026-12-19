package Module1;

public class MethodOverloading {
	
	static void add(double d, double b)
	{
		double c = d+b;
		System.out.println(c);
	}

	void add(int a, double c)
	{
		double z = a+c;
		System.out.println(z);
	}
	
	public static void main(String[] args) 
	{
		add(65.8, 98.5);
		MethodOverloading s1 = new MethodOverloading();
		s1.add(58, 98.5);
	}

}
