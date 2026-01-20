package scannerClass;
import java.util.*;

public class Practice15 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	String role=s.nextLine();
	String password=s.nextLine();
	
	if(role.equals("Admin")){
		if(password.equals("aabbcc"))
			System.out.println("valid user account");
		else
			System.out.println("invalid passsword");
			
}
	else if(role.equals("Manager")){
		if(password.equals("aabb11"))
			System.out.println("valid user account");
		else
			System.out.println("invalid passsword");
			
}
	else if(role.equals("User")){
		if(password.equals("uubb11"))
			System.out.println("valid user account");
		else
			System.out.println("invalid passsword");
			
}
	else
		System.out.println("not a valid user");
}
}
