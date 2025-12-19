package collections;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo1 {

	public static void main(String[] args) {
		List al =new ArrayList();
		System.out.println("Intial size of araylist "+al.size());
		al.add(10);
		al.add("FLM");
		al.add(10.22);
		al.add(true);
		al.add('S');
		System.out.println("New size of arraylist "+al.size());
		
		System.out.println(al.get(0));
		System.out.println(al.get(1));
		System.out.println(al.get(2));
		System.out.println(al.get(3));
		System.out.println(al.get(4));
		System.out.println("*************");
		
		for(int i=0;i<al.size();i++)
		{
			System.out.println(al.get(i));
		}
		
		al.add(10);
		al.add("FLM");
		
		al.add(10.22);
		al.add(true);
		al.add('S');
		
		for(int i=0;i<al.size();i++)
		{
			System.out.println(al.get(i));
		}
		System.out.println("New size of arraylist "+al.size());
		
		al.add(10);
		al.add("FLM");
		al.add(10.22);
		al.add(true);
		al.add('S');
		
		for(int i=0;i<al.size();i++)
		{
			System.out.println(al.get(i));
		}
		System.out.println("New size of arraylist "+al.size());
		System.out.println(al.contains("FLM")); //search operation.
	}

}
