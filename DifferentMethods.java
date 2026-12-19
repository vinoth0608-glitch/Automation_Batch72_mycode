package Module1;

public class DifferentMethods {
	
	public static void add()
	{
		int a = 10;
		int b = 4;
		int c =  a+b;
		System.out.print("Addition :"); 
		System.out.println(c);
	}
 
	 static void sub()
	 {
		 
		System.out.println("Subtraction"); 
	 }
	 
	 void mul()
	 {
		 
		System.out.println("Multiplication"); 
	 }
	 
	public static void main(String[] args) 
	{
		add();
		sub(); 
		DifferentMethods d = new DifferentMethods(); // Syntax for creating an object
		d.mul(); // this is how we can call non static method

	}

}
