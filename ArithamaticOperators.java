package Module1;

public class ArithamaticOperators {
	
	public static void add()
	{
		int a = 6;
		int b = 4;
		int c = a+b;
		System.out.print("Addition Result:");
		System.out.println(c);
	}
	
	public static void sub()
	{
		int a = 10;
		int b = 4;
		int c = a-b;
		System.out.print("Subtraction Result:");
		System.out.println(c);
	}
	
	public static void mul()
	{
		int a = 10;
		int b = 2;
		int c = a*b;
		System.out.print("Multiplication Result:");
		System.out.println(c);
	}
	
	 public static void div()
     {
             int a = 100;
             int b = 200;
             int c = b/a;
            System.out.print("Division Result:");
     		System.out.println(c);       
             
     }
     
     public static void mod()
     {
             int a=67;
             int b=100;
             int c=b%a;
            System.out.print("Mod Result:");
      		System.out.println(c);        
             
     }
	public static void main(String[] args) {
		
add();
sub();
mul();
div();
mod();
	}

}
