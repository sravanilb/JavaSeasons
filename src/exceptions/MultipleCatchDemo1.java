package exceptions;

public class MultipleCatchDemo1 {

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
		catch(ArithmeticException e)
		{
			System.out.println(e.getMessage());
			System.out.println("divide with non zero");
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println(e.getMessage());
			System.out.println("please print use crt index");
		}
		catch(Exception e) 
//always to good keep generic exception in catch block
//String str =null; if you can write one catch block to solve this null pointer exception
		{
			System.out.println(e.getMessage());
			System.out.println("Geeric exception found");
		}
		System.out.println("end of program");
	}

}
