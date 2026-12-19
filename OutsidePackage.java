package Module1;

public class OutsidePackage {
	
	private static void access()
	{
System.out.println("access from other package");
	}

	public void accessP()
	{
		System.out.println("access from other package");
	}
	
	protected static void accessPro()
	{
		System.out.println("access from other package");
	}
	
	static void accessDef()
	{
		System.out.println("access from other package");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
