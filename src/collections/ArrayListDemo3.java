package collections;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo3 {

	public static void main(String[] args) {
		List<Integer> name = new ArrayList<Integer>();
		System.out.println("Intial size " +name.size());
		name.add(10);
		name.add(20);
		name.add(30);
		name.add(40);
		System.out.println("updated size "+name.size());
		name.add(50);
		name.add(60);
		name.add(70);
		name.add(80);
		System.out.println("Latest size "+name.size());
		for(int i=0;i<name.size();i++)
		{
			System.out.println(name.get(i));
//If you want to print one by one you can use for-loop to retrieve			
		}
		//In ArrayList we call directly my variable name of arraylist
		System.out.println(name);

	}

}
