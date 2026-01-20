package has_A_Relation;

public class Task3Main {
public static void main(String[] args) {
	Task3 t=new Task3();
	System.out.println(t.setCompany("Dell").getCompany());
	System.out.println(t.getCpu().getModel());
	System.out.println(t.getRam().getSize());
}
}
