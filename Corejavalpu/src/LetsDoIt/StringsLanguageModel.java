package LetsDoIt;
import java.util.*;


public class StringsLanguageModel {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the sentence");
	String s=sc.nextLine();
	processString(s);
	
}

static void processString(String s) {
	for(int i=0;i<s.length();i++) {
		char ch=s.charAt(i);
		if(!((ch>='A' && ch<='Z' )||(ch>='a' && ch<='z' )|| ch==' ')) {
			System.out.println("Invalid Sentence");
			return;
		}
	}
	
	String[] arr=s.split(" ");
	int count=arr.length;
	System.out.println("Word Count: "+count);
	if(count%2!=0) {
		String result="";
		for(String word:arr) {
			String reversed="";
			for(int i=word.length()-1;i>=0;i--) {
				reversed+=word.charAt(i);
			}
			result+=reversed+" ";
		}
		System.out.print(result.trim());
	}
	
	else {
		String result="";
		for(int i=arr.length-1;i>=0;i--) {
			result+=arr[i]+" ";
		}
		System.out.print(result.trim());
	}
}
}
