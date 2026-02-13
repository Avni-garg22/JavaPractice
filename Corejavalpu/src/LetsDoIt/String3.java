package LetsDoIt;
import java.util.*;
public class String3 {
	
	public static boolean check(String user) {

		if(user.length()!=8) {
			System.out.println(user+" is an invalid username");

			return false;
		}
		
		for(int i=0;i<4;i++) {
			char ch=user.charAt(i);
			if(!(ch>='A'&& ch<='Z')){
				System.out.println(user+" is an invalid username");
				return false;
			}
		}
		
		if(user.charAt(4)!='@') {
			System.out.println(user+" is an invalid username");
			return false;
		}
		String s="";
		for(int i=user.length()-3;i<user.length();i++) {
			char ch=user.charAt(i);
			if(!(ch>='0'&&ch<='9')) {
				System.out.println(user+" is an invalid username");
				return false;
			}
			s+=ch;			
		}
		int num=Integer.parseInt(s);
		
		if(!(num>=101 && num<=115)) {
			System.out.println(user+" is an invalid username");
			return false;
		}
		return true;
	}
	
	public static String password(String user) {
		StringBuilder sb=new StringBuilder("TECH_");
		user=user.toLowerCase();
		int num=0;
		int c;
		for(int i=0;i<user.length()-4;i++) {
			char ch=user.charAt(i);
			c=ch;
			num+=c;		
		}
		String n=Integer.toString(num);
		sb.append(n);
		
		for(int i=user.length()-2;i<user.length();i++) {
			char ch=user.charAt(i);
			sb.append(ch);
		}
		return sb.toString();
	}
	
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the username");
	String user=s.nextLine();
	boolean ch=check(user);
	
	if(ch==true) {
		String ans=password(user);
		System.out.println("Password: "+ans);
	}
	
}
}
