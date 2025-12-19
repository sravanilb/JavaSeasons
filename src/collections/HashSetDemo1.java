package collections;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetDemo1 {

	public static void main(String[] args) {
		Set<String> hs = new HashSet<String>();
		System.out.println("size of hashSet "+hs.size());
		hs.add("banana");
		hs.add("Apple");
		//hs.add("Grape");
		System.out.println("size of hashSet "+hs.size());
		System.out.println(hs);
		
		hs.add("Mango");
		hs.add("Dragon Fruit");
		
		System.out.println(hs.add("Grape")); //indiates wheather it is inserted or not.
		//System.out.println(hs.add("Grape"));
		
		System.out.println("size of hashSet "+hs.size());
		System.out.println(hs);
		
		//using "for each loop" to retrieve the values one by one
		for(String temp:hs)
		{
			System.out.println(temp);
		}
		
		//Iteratable concept
		
		Iterator<String> it = hs.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
	}

}
