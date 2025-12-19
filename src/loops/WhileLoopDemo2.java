package loops;
import java.util.Scanner;
public class WhileLoopDemo2 {
	public static void main(String[] args) {	
		boolean status = false;
		while(status)
		{
			System.out.println("Enter some character");
			Scanner input = new Scanner(System.in);
// There is no direct method in scanner class to scan the char value
// One trick is use next() to scan the string and choose the first character which is at the Index.
			
			char ch= input.next().charAt(0);
			
			if(ch!='x' && ch!='X') 
			{
				System.out.println("you have entered "+ch+" character");
			}
			else
			{
				System.out.println("Entered x/X Game over");
				break;
			}
		}
		System.out.println("End of program");
	}

}
