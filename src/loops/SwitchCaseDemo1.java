package loops;

import java.util.Scanner;

public class SwitchCaseDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter date");
		Scanner input1 = new Scanner(System.in);
		int date = input1.nextInt();
		
		System.out.println("Enter Month");
		Scanner input2 = new Scanner(System.in);
		int month = input2.nextInt();
		
		System.out.println("Enter year");
		Scanner input3 = new Scanner(System.in);
		int year = input3.nextInt();
		
		System.out.format("%02d-%02d-%04d",date,month,year);
		
		String mon=null;
		switch(month) {
		case 1:
			mon = "Jan";
			break;
		case 2:
			mon = "Feb";
			break;
		case 3:
			mon = "Mar";
			break;
			case 4:
				mon = "Apr";
				break;
			case 5:
				mon = "May";
				break;
			case 6:
				mon = "Jun";
				break;
			case 7:
				mon = "Jul";
				break;
			case 8:
				mon = "Aug";
				break;
			case 9:
				mon = "Sep";
				break;
			case 10:
				mon = "Oct";
				break;
				default:
					System.out.println("Incorrect month");
		}
		System.out.println();
		
		System.out.format("%02d-%s-%04d",date,mon,year);
		

	}

}
