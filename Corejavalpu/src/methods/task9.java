package methods;

public class task9 {
public static void main(String[] args) {
	System.out.println(grade(20,30,10));
}
public static char grade(int a,int b,int c) {
	int total=a+b+c;
	if(total>100)
		return 'A';
	else if(total<=100 && total>70)
		return 'B';
	else
		return 'C';
}
}
