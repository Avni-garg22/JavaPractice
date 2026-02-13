package LetsDoIt;
import java.util.*;

public class String2 {
	public static boolean check(String s) {
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(!((ch>='A'&&ch<='Z')||(ch>='a'&& ch<='z')||(ch==' '))) {
				return false;
			}
		}
			return true;
	}
	
	public static boolean subSequence(String man, String woman) {

	    String small, large;

	    if (man.length() <= woman.length()) {
	        small = man;
	        large = woman;
	    } else {
	        small = woman;
	        large = man;
	    }

	    int i = 0, j = 0;

	    while (i < small.length() && j < large.length()) {
	        if (small.charAt(i) == large.charAt(j)) {
	            i++;
	        }
	        j++;
	    }
	    
	    return i==small.length();
	}

	
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the man name");
	String man=sc.nextLine();
	System.out.println("Enter the woman name");
	String woman=sc.nextLine();
	
	boolean b=check(man);
	boolean b2=check(woman);
	
	if(b==false && b2==false) {
		System.out.println("Both "+man+" and "+woman+" are invalid names");
	}else if(b==false) {
		System.out.println(man+" is an invalid name");
	}else if(b2==false)
		System.out.println(woman+" is an invalid name");
	else {
		man=man.toLowerCase().trim();
		woman=woman.toLowerCase().trim();
		if(subSequence(man,woman)) {
			System.out.println("compatible");
			int comp=Math.abs(man.length()-woman.length());
			System.out.println(comp);
		}else
			System.out.println();
	}
	
	
}
}
