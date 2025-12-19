package arrays;
import java.util.Iterator;
public class ArrayDemo3 {
	public static void main(String[] args) {
		String[] s = new String[5]; //Array 
		for(int i=0;i<s.length;i++)
		{
			System.out.println(s[i]);
		}
		System.out.println("break");
		s[2]="season";
		s[3]="java";
		s[4]="sra";
		/*for(int i=0;i<s.length;i++)
		{
			System.out.println(s[i]);
		}*/
		
		//for each loop 
		for(String temp:s)
		{
			System.out.println(temp);
		}
		
		//Iterator method in Array cannot be used because it is a collection method. .
		/*terator<String> temp = s.iterator();
		while(temp.hasNext())
		{
			System.out.println(temp.next());
		}*/
				

	}

}
