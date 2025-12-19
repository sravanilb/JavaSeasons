package sorting;

import java.util.Arrays;

public class Sorting {

	public static void main(String[] args) {	
		int[] arr = {3,1,5,4,2};
		
		System.out.println(Arrays.toString(arr));
		bubblesort(arr);
		System.out.println(Arrays.toString(arr));
		
		selectionSort(arr);
	}

	private static void selectionSort(int[] arr) {
		
		getMaxIndex(arr,0,4);
		
	}

	private static int getMaxIndex(int[] arr, int start, int end) {
		int max=start;
		for(int i=0;i<=end;i++)
		{
			if(arr[max]<arr[i])
			{
				
			}
		}
		
		return 0;
		
		
	}

	private static void bubblesort(int[] arr) {
//outer loop for passes, Here we have 5 elements in array, So total 4 passes should happen 
// so (array.lenth-1) we sould iterate
		for(int i=0;i<arr.length-1;i++)
		{
			for(int j=0;j<arr.length-1;j++)
			{
				if(arr[j]>arr[j+1])
				{
					int temp = arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		
		
	}
	

}
