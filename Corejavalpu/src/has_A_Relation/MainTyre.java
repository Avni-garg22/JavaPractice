package has_A_Relation;

public class MainTyre {
	
public static void main(String[] args) {
	
	CarT c=new CarT("BMW");
	int n=c.getTyre().length;
	for(int i=0;i<n;i++) {
	System.out.println(c.getTyre()[i].getCompany());
	}
	
//	for(Tyre t:c.getTyre()) {
//		System.out.println(t.getTyre());
//	}

}
}
