package loops;
import java.util.*;

public class Practice2 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	char start=s.next().charAt(0);
	char end=s.next().charAt(0);
	
	for(char c=start;c<=end;c++)
	{
		int c1=(int)c;
		System.out.println(c+"->"+c1);
	}
}
	
	
}
