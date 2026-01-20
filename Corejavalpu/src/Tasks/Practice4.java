package Tasks;

public class Practice4 {
public static void main(String[] agrs) {
	//A telecom company sends alerts
	double limit=2000;
	double usage= 560;
	double usagePercent = usage * 100 / limit;
	System.out.println((usagePercent>=90)?"Alert":"No Alert");
	System.out.println(usagePercent);	
}
}
