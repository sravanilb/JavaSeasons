package exceptions;

public class MultipleCatchDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] num = {10,20,30};
		//String str ="FLM";
		String str =null;
		try
		{
		int result = num[2]/2;
		
		System.out.println(result);
		System.out.println(str.length());
		}
		catch( ArithmeticException | ArrayIndexOutOfBoundsException | NullPointerException e)
		{
			System.out.println(e.getMessage());
			System.out.println("divide with non zero");
		}
		System.out.println("end of program");
	}

}
