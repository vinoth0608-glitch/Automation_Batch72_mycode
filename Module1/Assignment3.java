package Module1;

public class Assignment3 
{

public static void main(String[]args) 
{
	System.out.println("this is main menthod");
	add();
	div();
	
	}
	public static void add() 
	{
		sub();
		System.out.println("This is addition method");
	}

	public static void sub()
	{
		System.out.println("this is Subtraction method");
	}

	public static void mul()
	{
		System.out.println("This is Multiplication methos");
	}

	public static void div()
	{
		mul();
		System.out.println("This is division");
	}
}
