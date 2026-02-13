package LetsDoIt;
import java.util.*;

public class String4M {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter String: ");
	String in=s.nextLine();
	in=in.toUpperCase().trim();
	StringBuilder sb=new StringBuilder(in);

	Map<Character,Integer> m=new LinkedHashMap<>();
	for(int i=0;i<in.length();i++) {
		char ch=in.charAt(i);
		m.put(ch,m.getOrDefault(ch,0)+1);
	}
	System.out.println(m);
	StringBuilder g1=new StringBuilder("");
	StringBuilder g2=new StringBuilder("");
	int count=0;
	for(Map.Entry<Character,Integer> e: m.entrySet()) {
		if(e.getValue()%2==0) {
			g1.append(e.getKey());
		}else if(e.getValue()%2!=0) {
			if(e.getValue()==1)count++;
			g2.append(e.getKey());}
	}
	
	StringBuilder bb=new StringBuilder("");
	Map<Character, Integer> used = new HashMap<>();
	bb.append(g1);
	bb.append(g2);
	
	for(int j=0;j<bb.length();j++) {
		char ch=bb.charAt(j);
	used.put(ch,used.getOrDefault(ch, 0)+1);
	}
	for (int j = 0; j < in.length(); j++) {
	    char ch = in.charAt(j);

	    int total = m.get(ch);
	    int alreadyUsed = used.getOrDefault(ch, 0);

	    if (alreadyUsed < total) {
	        bb.append(ch);
	        used.put(ch, alreadyUsed + 1);
	    }
	}
if(in.length()%2==0) {
		int mid=in.length()/2;
		bb.insert(mid, count);
}else {
	int mid=(in.length()+1)/2;
	bb.insert(mid, count);}
		System.out.println(bb.toString());
}
}
