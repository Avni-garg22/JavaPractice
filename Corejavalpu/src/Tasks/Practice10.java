package Tasks;

public class Practice10 {
public static void main(String[] args) {
	//Restaurant bill split system
int bill=1000;
int people=5;
double gst= 18;
double total= bill+(bill*gst/100);
System.out.println(total/people);
}
}
