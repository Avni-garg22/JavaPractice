//6.A Car has an Engine. Create the engine with the help of helper method when required
package has_A_Relation;

public class Task6 {
private String company;
private Engine engine;

Task6(String company){
	this.company=company;
}

//helper method
private Engine createEngine() {
	return new Engine().setPower("20000cc");
}

public Engine getEngine() {
	if(engine==null) {
		engine=createEngine();
	}
	return engine;
}


//engine class
class Engine{
	private String power;
	public String getPower() {
		return power;
	}
	public Engine setPower(String power) {
		this.power = power;
		return this;
	}
}

//main method
public static void main(String[] args) {
	Task6 t=new Task6("bmw");
	System.out.println(t.company);
	System.out.println(t.getEngine().getPower());
	
}
}
