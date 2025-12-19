package arrays;

public class TwoDimArrayDemo2 {

	public static void main(String[] args) {
		String[][] arr = new String[3][4];
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println();
		arr[0][0]="Srinu";
		arr[1][1]="Jyothi";
		arr[2][2]="Sravani";
		arr[2][3]="Mourya";
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	} 
	

}
