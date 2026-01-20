package Tasks;

public class Practice9 {
public static void main(String[] args) {
	//Scholarship eligibility
	double marks=80;
	long income=350000;
	boolean sportsQuota=true;
	boolean Ncc=true;
	
	System.out.println((marks>=85.0 && income<300000 && sportsQuota && Ncc)?"Eligible":"not eligible");	
}
}
