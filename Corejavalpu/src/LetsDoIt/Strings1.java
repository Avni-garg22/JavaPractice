package LetsDoIt;
import java.util.*;

public class Strings1 {
	public void wordCount(String st) {
		String[] arr=st.split(" ");
		int count=arr.length;
		StringBuilder result=new StringBuilder("");
		if(count%2==0) {
			
			for(int i=arr.length-1;i>=0;i--) {
				result.append(arr[i]+" ");
			}
			System.out.println(result.toString());
		}
		else {
			
			for(int i=0;i<arr.length;i++) {
				String word=arr[i];
				StringBuilder rev=new StringBuilder(word);
//				result.append(rev.reverse()).append(" ");  //shortway
				rev=rev.reverse();
				result.append(rev+" ");
			}
			System.out.println(result.toString());
		}
	}
	
	
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the sentence");
	String st=s.nextLine();
	
	for(int i=0;i<st.length();i++) {
		char ch=st.charAt(i);
		if(!((ch>='A' && ch<='Z')|| (ch>='a' && ch<='z')|| (ch==' ')) ){
			System.out.println("Invalid Sentence");
			return;
		}
	}
	Strings1 t=new Strings1();
	t.wordCount(st);
}
}


