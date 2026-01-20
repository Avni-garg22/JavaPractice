package has_A_Relation;

public class Task8Driver {
public static void main(String[] args) {
	Task8Smartphone s=new Task8Smartphone("Samsung");
	SIM sim1=new SIM(921575555L);
	SIM sim2=new SIM(5353443435L);
	
	s.addSim(sim1);
	s.addSim(sim2);
	
	s.display();
	
}
}
