package arrays;

public class TwoDimArrayDemo1 {

	public static void main(String[] args) {
		int[][] arr = new int[2][3];
		
		System.out.println("no.of rows "+arr.length); // we will get row length
// To get column length you should remember like no. of columns in a ROW
		System.out.println("no.of columns in 1st row "+arr[0].length);
		System.out.println("no.of columns in 2nd row "+arr[1].length);
		
		for(int i=0;i<arr.length;i++) 
		{
			for(int j=0;j<arr[i].length;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		
		arr[0][0]=10;
		arr[0][1]=20;
		arr[0][2]=30;
		
		arr[1][0]=40;
		arr[1][1]=50;
		arr[1][2]=60;
		
		for(int i=0;i<2;i++) 
		{
			for(int j=0;j<3;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}

}
