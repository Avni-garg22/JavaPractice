package LogicalQuestions;
import java.util.*;

public class TechNum{
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	
	int temp=n;
	int temp2=n;
	int count=0;
	
	while(temp>0) {
		count++;
		temp/=10;
	}
	
	if(count%2==0) {
	count/=2;
	int pow=1;
	
	while(count>0) {
		pow*=10;
		count--;
	}
	
	int last=temp2%pow;
	int first=temp2/pow;
	
	int sum=last+first;
	int square=sum*sum;
if(square==n) {
		System.out.println("Tech num");
	}else
		System.out.println("not a tech num");
}
	else
		System.out.println("not a tech number");
otherMeth(n);
}

public static void otherMeth(int n) {
	//other method (optimal)
	
	int digits=String.valueOf(n).length();
	
	if(digits%2!=0) {
		System.out.println("not a tech num");
		return;
	}
	
	int half=digits/2;
	int pow =(int) Math.pow(10, half);
	
	int first=n/pow;
	int last=n%pow;
	int sum=last+first;
	
	if(sum*sum== n)
		System.out.println("tech number");
	else
		System.out.println("not a tech number");
}
}