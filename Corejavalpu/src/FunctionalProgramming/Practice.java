package FunctionalProgramming;
import java.util.*;

public class Practice {
	private String s;
	private double d;
	
	Practice(String s,double d){
		this.s=s;
		this.d=d;
	}
	
	public double getMarks() {
		return d;
	}
	
	public String getName() {
		return s;
	}
	
	public String toString() {
		return s+" "+d;
	}
	public static void main(String[] args) {		
	
//student name and marks and sort acc to marks using lambda
	List<Practice> l=new ArrayList<>();
	l.add(new Practice("Avi",100));
	l.add(new Practice("Avnni",70));
	l.add(new Practice("Srihti",90.70));
	l.add(new Practice("prithvi",35.0));
	l.add(new Practice("munno",59.20));
	
	Collections.sort(l,(s1,s2)->Double.compare(s1.getMarks(),s2.getMarks()));
	for(Practice p:l) {
		System.out.println(p);
	}
	 
}
}