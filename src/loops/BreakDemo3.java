package loops;

public class BreakDemo3 {

	public static void main(String[] args) {
		int count=0;
		label1:
		for(int i=1;i<=10;i++)
		{
			for(int j=1;j<=10;j++)
			{
				if(i==5)
				{
					break label1; 
//you want to break the whole loop when i==5, but you don't write the condition in 
	//outer for loop so your using label concept here inside the inner loop.
					//instead of "label1", you can use the any string eg: santhosh
				}
				else
				{
					System.out.println(i+ " "+j);
					count++;
				}

			}
		}
		System.out.println("No.of looping done "+count);
		System.out.println("end of program");

	}

}
