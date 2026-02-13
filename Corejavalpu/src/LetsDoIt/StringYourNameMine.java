package LetsDoIt;

import java.util.*;

public class StringYourNameMine {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the man name");
	String s=sc.nextLine();
	System.out.println("Enter the woman name");
	String s2=sc.nextLine();
	
	processName(s,s2);
}

static void processName(String s,String s2) {
	
	for(int i=0;i<s.length();i++) {
	char ch=s.charAt(i);
	if(!((ch>='A'&& ch<='Z')||(ch>='a'&& ch<='z')||ch==' ')) {
		System.out.println("invalid name");
		return;
	}
	else {
		int a=0;
		int b=0;
		while(a<s.length()){
			while(b<s2.length()) {
				if(s.charAt(a)==s2.charAt(b)) {
					b++;
					a++;
				}
				else {
					a++;
				}
			}
		}
		
		if(a==s.length()-1) {
			System.out.println("made for each other");
		}
	}
}
}
}