package DSA;
import java.util.*;

public class NonRepeatingChar {
public static void main(String[] args) {
	
	Scanner s=new Scanner(System.in);
	String st=s.nextLine();
	int[] freq= new int[256];
	
	
	for(int i=0;i<st.length();i++) {
		freq[st.charAt(i)]++;
	}
	
	for(int i=0;i<st.length();i++) {
		if(freq[st.charAt(i)]==1) {
			System.out.println(st.charAt(i));
			break;
		}
	}

	
}
}

