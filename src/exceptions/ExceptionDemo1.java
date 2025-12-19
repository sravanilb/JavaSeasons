package exceptions;

public class ExceptionDemo1 {

	public static void main(String[] args) {
		int x=10;
		int y=0;
		try
		{
		System.out.println("Quotient is " +x/y);
		System.out.println("Quotient is " +x%y);
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
			System.out.println();
			e.printStackTrace();
			System.out.println("Please assign non-zero value to y");
		}
		System.out.println("End of Program");
		
	}

}
