package loops;

public class SwitchCaseRules {

	public static void main(String[] args) {
		int a=50;
// a can be int/byte/short/char/String
		// we cannot use long,float,double,boolean data type
		switch (a) {
		case 10: {
			System.out.println("a is 10");
			break;
		}
		case 20:{
				System.out.println("a is 20");
				break;
			}
		
		default:
			System.out.println("a is invalid");
			break;
		}

	}

}
