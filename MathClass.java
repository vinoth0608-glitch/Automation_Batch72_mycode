package Module1;

import java.lang.Math;

public class MathClass {

public static void add()
{
	long d = Math.addExact(4464, 45454545);
	System.out.print("Addition result: ");
	System.out.println(d);	
}
	
public static void sub()
{
	 long g = Math.subtractExact(444545, 78787878);
	 System.out.print("Subtraction result: ");
	 System.out.println(g);
   
}

public static void mul()
{

	long f = Math.multiplyExact(8955477, 214);
	System.out.print("Multiplication result: ");
	 System.out.println(f);

}
	public static void main(String[] args) {
		
		add();
		sub();
		mul();
			
	}

}
