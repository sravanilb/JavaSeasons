package patterens;

public class Pattern {

	public static void main(String[] args) {
		
		//Pattern1(5);
		
		//Pattern2(5);
	
		//Pattern3(5);
		//pattern4(5);
		pattern4b(5);
	}

	private static void pattern4b(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(j);
			}
			System.out.println();
		}
		
	}

	private static void pattern4(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(i);
			}
			System.out.println();
		}
		
	}

	private static void Pattern3(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n-i+1;j++) {
			System.out.print("*");
			}
			System.out.println();
		}
	}

	private static void Pattern2(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
		
	}

	private static void Pattern1(int n) {
		for(int i =1;i<=n;i++) {
			for(int j=1; j<=n; j++) {
				System.out.print("*");
				
			}
			System.out.println();
		}
			
	}

}
