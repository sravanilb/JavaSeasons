package collections;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo2 {

	public static void main(String[] args) {
		List<String> name = new ArrayList<String>();
		System.out.println(name.size());
		name.add("Sravani");
		name.add("Mourya");
		name.add("Jyothi");
		name.add("Srinu");
		System.out.println(name.size());
		name.add("Om");
		name.add("Bhem");
		name.add("Bhush");
		name.add("Devil");
		System.out.println(name.size());
		for(int i=0;i<name.size();i++)
		{
			System.out.println(name.get(i));
		}

	}

}
