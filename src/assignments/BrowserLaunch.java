package assignments;
import java.util.Scanner;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
public class BrowserLaunch {
	public static void main(String[] args) {
		System.out.println("Enter the browser");
		Scanner input = new Scanner(System.in);
		String browser = input.next();
		//int a =input.nextInt();
		
		switch(browser.toLowerCase()) {
		case "chrome":
			new ChromeDriver();
			break;
		case "Edge":
			new EdgeDriver();
			break;
		default:
			System.out.println("Write valid browser");
		} 
		
		/*	if(browser.equalsIgnoreCase("chrome")) {
			new ChromeDriver();
		}
		
 You are comparing Strings using ==, but in Java that compares references, not actual values.
That’s why even though you typed chrome, your code went to the else part and printed Invalid browser.
		
		else if(browser.equalsIgnoreCase("Edge")) {
			new EdgeDriver();
		}
		else {
			System.out.println("Invalid browser");
		} 
		
		Use == for primitives.

				Use .equals() (or similar methods) for objects. 
		
		if(a==10) {
			System.out.println("you got it");
		}
		else {
			System.out.println("not got it");
		}*/
	}
}
