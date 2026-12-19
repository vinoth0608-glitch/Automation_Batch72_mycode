package Module1;

public class LoginToAmazon { 
	
	public static void login(String S1)
	{
		
		String r = S1;
		System.out.print("Enter login email: ");
		System.out.println(r);
		
	}
	
       void login(long l)
	{
		long l1 = l;
		System.out.print("Login with is mobile number: ");
		System.out.println(l1);
	}

	public static void main(String[] args) {
		
	login("vinoth0608@gmail.com");
	LoginToAmazon l2 = new LoginToAmazon();
	l2.login(938114635);

	}

}
