package TopBrainTest;

public class Test2Lazy {
private String brand;
private SIM sim;

Test2Lazy(String brand){
	this.brand=brand;
}

public String getBrand() {
	return brand;
}

public void addSim(SIM sim) {
	this.sim=sim;
}
void check() {
	if(sim!=null) {
		System.out.println(brand+" "+sim.getNumber());
	}else
		System.out.println("Sim not inserted");
}


public static void main(String[] args) {
	Test2Lazy t=new Test2Lazy("Samsung");
	SIM sim=new SIM(9214567112l);
	t.addSim(sim);
	t.check();
}
}
