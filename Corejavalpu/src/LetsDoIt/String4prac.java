package LetsDoIt;
import java.util.*;

public class String4prac {
	
	
	
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the input");
	String st=s.nextLine();
	
	for(int i=0;i<st.length();i++) {
		char ch=st.charAt(i);
		if(!((ch>='A'&& ch<='Z')||(ch>='a'&&ch<='z'))) {
			System.out.println("invalid input");
			return;
		}
	}
	
	String u=st.toUpperCase();
	
	LinkedHashMap<Character,Integer> h=new LinkedHashMap<>();
	for(int i=0;i<u.length();i++) {
		char ch=u.charAt(i);
		h.put(ch, h.getOrDefault(ch, 0)+1);
	}
	
	int count=0;
	StringBuilder g1=new StringBuilder();
	StringBuilder g2=new StringBuilder();
	
	for(Map.Entry<Character,Integer> e:h.entrySet() ) {
		if(e.getValue()%2==0) {
			g1.append(e.getKey());
		}else{
			g2.append(e.getKey());
			if(e.getValue()==1) count++;
		}
	}
	
	StringBuilder sb=new StringBuilder();
	sb.append(g1).append(g2);
	
	for (Map.Entry<Character,Integer> e : h.entrySet()) {
	    char ch = e.getKey();
	    int remaining = e.getValue() - 1;

	    while (remaining-- > 0) {
	        sb.append(ch);
	    }
	}


	
    if (count > 0) {
        int mid = (sb.length() % 2 == 0)
                ? sb.length() / 2
                : sb.length() / 2 + 1;
        sb.insert(mid, count);
    }

	System.out.println("Encrypted outpur: "+sb);
	
}
}
