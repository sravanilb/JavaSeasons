package arrays;

import objectandclass.Person;

public class ArrayDemo4 {

	public static void main(String[] args) {
		Person[] p=new Person[5];
		for(int i=0;i<p.length;i++)
		{
			System.out.println(p[i]);
		}
		
		System.out.println("**************");
		

		p[0]=new Person(); //we are intilizing the objects 
		p[1]=new Person();
		p[2]=new Person();
		p[3]=new Person();
		p[4]=new Person();
		
		for(int i=0;i<p.length;i++)
		{
			//System.out.println(p[i]);
			System.out.println(p[i].name);
			System.out.println(p[i].age);
			System.out.println(p[i].ph);
		}
		
		System.out.println("**************");
		
		//System.out.println(p[i]);
		
		p[0].name ="john";
		p[0].age =10;
		p[0].ph = 213456789;
		
		for(int i=0;i<p.length;i++)
		{
			System.out.println(p[i].name);
			System.out.println(p[i].age);
			System.out.println(p[i].ph);
		}
	}

}
