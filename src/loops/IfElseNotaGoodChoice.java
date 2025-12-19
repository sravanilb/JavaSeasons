package loops;

import java.util.Scanner;

public class IfElseNotaGoodChoice {

	public static void main(String[] args) {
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
		if(month==1) {
			mon = "Jan" ;
		}
		if(month==2) {
			mon = "Feb" ;
		}
		if(month==12) {
			mon = "mar" ;
		}
		if(month==3) {
			mon = "Apr" ;
		}if(month==4) {
			mon = "May" ;
		}
		if(month==5) {
			mon = "Jun" ;
		}
		if(month==6) {
			mon = "Jul" ;
		}
		if(month==7) {
			mon = "Aug" ;
		}
		if(month==8) {     // 1. we can write multiple if conditions 
			mon = "Sep" ;  //2. or we can write like if, else if, else
		}if(month==9) {    //3. genrelly like if, else
			mon = "Oct" ;
		}
		if(month==10) {
			mon = "Nov" ;
		}
		if(month==11) {
			mon = "Dec" ;
		}
		else
		{
			System.out.println("month is invalid");
		}
		System.out.println();
		
		System.out.format("%02d-%s-%04d",date,mon,year);
		

	}

}
