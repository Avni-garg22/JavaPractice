package LetsDoIt;
import java.util.*;

public class StringManipulate {
	
	public static String processString(String str,int k) {
		
		String rev=new StringBuilder(str).reverse().toString();
		StringBuilder result=new StringBuilder();
		for(char ch:rev.toCharArray()) {
			result.append(receiveCorrect(ch));
		}
		String res=result.toString();
		StringBuilder rot=new StringBuilder();
		TreeSet<Character> t=new TreeSet<>();
		for(char ch:res.toCharArray()) {
			if(!t.contains(ch)) {
			t.add(ch);
			rot.append(ch);
			}
			
		}
		
		int l=rot.length();
		k=k%l;
		String rott=rot.toString();
		String finalR=rott.substring(l-k)+rott.substring(0,l-k);
		return finalR;
	}
	
	public static char receiveCorrect(char ch) {
		
		char lower=Character.toLowerCase(ch);
		
		switch(lower) {
		case 'a': return processing(lower,'e');
		
		case 'e': return processing(lower,'i');
		
		case 'i': return processing(lower,'o');
		
		case 'o': return processing(lower,'u');
		
		case 'u': return processing(lower,'a');
		
		default: return ch;
		}
		
	}
	
	public static char processing(char orig,char newC) {
		return Character.isUpperCase(orig)?Character.toUpperCase(newC):newC;
	}
	
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	
	int T=sc.nextInt();
	while(T-->0) {
		String str=sc.next();
		int k=sc.nextInt();
		System.out.println(processString(str,k));
	}
	sc.close();
}
}
