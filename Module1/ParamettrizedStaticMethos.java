package Module1;

public class ParamettrizedStaticMethos {
	
	public static void add(int a, int b)
	{
		int c = a+b;
		System.out.print("Addition Result: ");
		System.out.println(c);
	}

	static void sub(int a, int b)
	{
		int c = a-b;
		System.out.print("Subtraction Result: ");
		System.out.println(c);
	}
	
	 void mul(int a, int b)
	 {
		int c = a*b;
		System.out.print("multiplication Result: ");
		System.out.println(c);
		
	 }
	 
	public static void main(String[] args) 
	
	{
		add(6, 4);
		sub(10,4);
		ParamettrizedStaticMethos p=new ParamettrizedStaticMethos();
p.mul(2,3);
	}

}
