package LetsDoIt;
import java.util.*;
public class ques1JavaAss {
	public String processWords(String firstWord,String secondWord) {
		if(firstWord.contains(" ") || secondWord.contains(" "))
		    return firstWord + " is an invalid word";
		
		String rev=new StringBuilder(firstWord).reverse().toString();
		if(secondWord.equalsIgnoreCase(rev)) {
			StringBuilder sb=new StringBuilder(rev.toLowerCase());
			
			for(int i=0;i<sb.length();i++) {
				char ch=sb.charAt(i);
				if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
					sb.setCharAt(i, '@');
				}
			}
			return sb.toString();
			
		}
		
		else {
			String combine=(firstWord+secondWord).toUpperCase();
			
			StringBuilder vowels=new StringBuilder();
			StringBuilder conson=new StringBuilder();
			int v=0,c=0;
			
			for(int i=0;i<combine.length();i++) {
				char ch=combine.charAt(i);
				if(ch>='A' && ch<='Z') {
			if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
				v++;
				   if (vowels.indexOf(String.valueOf(ch)) == -1) {
                       vowels.append(ch);
                   }
			}else {
				c++;
				   if (conson.indexOf(String.valueOf(ch)) == -1) {
                       conson.append(ch);
                   }
			}
				
			}
		}
			
			if(v>c) return vowels.length() >= 2 ? vowels.substring(0, 2) : vowels.toString();
			else if(c>v) return conson.length() >= 2 ? conson.substring(0, 2) : conson.toString();
			else return "Vowels and consonants are equal";
		}
				
	}
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	String firstWord=s.nextLine();
	String secondWord=s.nextLine();
	
	ques1JavaAss p=new ques1JavaAss();
	System.out.println(p.processWords(firstWord,secondWord));
}
}
