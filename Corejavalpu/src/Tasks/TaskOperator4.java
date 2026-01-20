package Tasks;

public class TaskOperator4 {
public static void main(String[] args) {
	int total=4000;
	String membership="Premium";
	int visit=3;
	boolean check=(total>2000 && membership=="Premium" || visit>1) ;
	System.out.println(check==true? total - (total * 20 / 100):total);
}
}
