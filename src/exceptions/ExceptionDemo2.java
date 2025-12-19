package exceptions;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class ExceptionDemo2 {

	public static void main(String[] args) throws InterruptedException, FileNotFoundException {
		System.out.println("Hello world ..");
		FileInputStream f = new FileInputStream("C:\\Users\\Dell\\eclipse-workspace\\abc.txt");
		int x=10;
		int y=2;
		System.out.println("sum of "+(x+y));

	}

}
