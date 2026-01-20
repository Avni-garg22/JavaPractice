package Comparable;

import java.util.ArrayList;
import java.util.Collections;

public class ChocolateDriver {
	
	public static void main(String[] args) {
		ArrayList<Chocolate> ar=new ArrayList<>(); //generic type(chocolate type)
		ar.add(new Chocolate(3,"DairyMilk",100));
		ar.add(new Chocolate(1,"KitKat",50));
		ar.add(new Chocolate(2,"5Star",30));
		ar.add(new Chocolate(4,"Bounville",150));
		ar.add(new Chocolate(5,"MilkyBar",20));
		
		System.out.println(ar); //but here ar is cholocate type which sort method doesn't know about it
		//we need to explicitly to casting or
		//implemets class u r taking
		
		//sort method is present inside collection
		for(Chocolate c: ar) {
			System.out.println(c);
		}
		Collections.sort(ar);
		
		for(Chocolate c: ar) {
			System.out.println(c);
		}
		
//non-generic type
//		ArrayList al=new ArrayList();
//		al.add(10);
//		al.add(123);
//		al.add(24);
//		Collections.sort(al);
//		System.out.println(al);
		
	}
}
