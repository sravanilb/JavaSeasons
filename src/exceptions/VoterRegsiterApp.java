package exceptions;

import java.util.Scanner;

public class VoterRegsiterApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("welcome");
		System.out.println("Enter ur details");
		System.out.println("age");
		
		Scanner input = new Scanner(System.in);
		int age = input.nextInt();
		if(age>=18)
		{
			System.out.println("your Eligible please vote");
		}
		else
		{
			//System.out.println("Not Eligible");
			throw new InvalidAgeException();
		}
		System.out.println("End of program..");
	}

}
