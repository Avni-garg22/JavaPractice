package LogicalQuestions;
import java.util.*;

public class question8 {
	public static void main(String[] args) {
		//pallindrome
		Scanner s=new Scanner(System.in);
		String sub=s.nextLine();
		int i=0;
		int n=sub.length();
		int j=n-1;
		boolean check=true;
		while(i<n) {
			if(sub.charAt(i)!=sub.charAt(j)) {
				check=false;
			}
			i++;
			j--;
		}
		System.out.println(check);
	}

}
