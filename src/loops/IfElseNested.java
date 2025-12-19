package loops;

import java.util.Scanner;

public class IfElseNested {

	public static void main(String[] args) {
		System.out.println("Enter ur department");
		Scanner input1 = new Scanner(System.in);
		String department = input1.next();
		
		
		Scanner input2 = new Scanner(System.in);
		System.out.println("Enter ur Salary");
		double Sal = input2.nextDouble();
		
		//nested-If
		if(department.equalsIgnoreCase("non it"))
		{
			if(Sal>0 && Sal <=10000) 
			{
				Sal = Sal+(Sal*0.1);
			}
			else if(Sal>10000 && Sal<=20000) 
			{
				Sal = Sal+(Sal*0.2);
			}
			else
			{
				Sal = Sal+(Sal*0.3);
			}
			System.out.println(Sal);
			
		}
		else if(department.equals("it"))
		{
			if(Sal>0 && Sal <=10000) 
			{
				Sal = Sal+(Sal*0.2);
			}
			else if(Sal>10000 && Sal<=20000) 
			{
				Sal = Sal+(Sal*0.3);
			}
			else
			{
				Sal = Sal+(Sal*0.4);
			}
			System.out.println(Sal);
			
		}
		else
		{
			System.out.println("Entered incorrect department");
		}
		

	}

}
