package has_A_Relation;

public class MainDriver {
	
  public static void main(String[] args) {
	
	  Car c=new Car();
     
	  c.getEngine().setHp(1200);
// System.out.println(c.e.getHp()); //can directly do so,set e as private
System.out.println(c.setBrand("nmj").getEngine().getHp());
}
}
 