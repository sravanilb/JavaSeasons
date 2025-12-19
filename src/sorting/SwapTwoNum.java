package sorting;

public class SwapTwoNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=10;
		int b=20;
		System.out.println("before swap ");
		System.out.println(a);
		System.out.println(b);
		
		//using 3rd variable we can swap
		
		int temp=0;
		temp=a;
		a=b;
		b=temp;
		System.out.println("After swap ");
		System.out.println(a);
		System.out.println(b);
		

	}

}
