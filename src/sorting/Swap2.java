package sorting;

public class Swap2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10;
		int b=20;
		System.out.println("before swap ");
		System.out.println(a);
		System.out.println(b);
		
		//using 3rd variable we can swap
		
	    a = a+b; //a=30
	    b=a-b; //30-20 =10 so b=10
	    a=a-b;
		
		System.out.println("After swap ");
		System.out.println(a);
		System.out.println(b);
		
		int[] arr= {4,6,7,8,9};
		System.out.println(arr.length);
		

	}

}
