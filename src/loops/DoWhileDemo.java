package loops;

import java.util.Scanner;

public class DoWhileDemo {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		String name;
		String pwd;
		do
		{
			System.out.println("enter name");
			name = input.next();
			System.out.println("enter password");
			pwd = input.next();
			if(name.equals("reyaz") && pwd.equals("1344")) {
				System.out.println("welcome to search hotel page");
				break;
			}
			else
			{
				System.out.println("invalid values");
			}
		}while(false);
	}

}
