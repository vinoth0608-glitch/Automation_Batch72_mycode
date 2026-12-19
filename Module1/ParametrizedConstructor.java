package Module1;

public class ParametrizedConstructor {
	
	ParametrizedConstructor(int a, double b)
	{
		double c = a+b;
		System.out.print("Result: ");
		System.out.println(c);
	}
	
	ParametrizedConstructor(String s)
	{
		System.out.println(s);
	}

	public static void main(String[] args) {
		
		new ParametrizedConstructor(3, 4.5);
		new ParametrizedConstructor("New world");
		

	}

}
