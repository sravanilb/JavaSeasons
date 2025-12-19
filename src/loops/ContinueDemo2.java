package loops;

public class ContinueDemo2 {

	public static void main(String[] args) {
		int count=0;
		for(int i=1;i<=10;i++)
		{
			for(int j=1;j<=10;j++)
			{
				if(i==5)
				{
					continue;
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
