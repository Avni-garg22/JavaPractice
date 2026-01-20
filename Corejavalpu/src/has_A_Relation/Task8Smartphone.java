package has_A_Relation;

public class Task8Smartphone {
private String company;
private SIM[] sims=new SIM[2];

Task8Smartphone(String company) {
	this.company=company;
}

int i=0;
public void addSim(SIM sim) {
	if(i<sims.length) {
		sims[i]=sim;
		i++;
	}else
		System.out.println("no space for sim");
}

public void display() {
	System.out.println(company);
	for(int i=0;i<sims.length;i++) {
	System.out.println("SIM "+(i+1)+" has: " +sims[i].getNumber());
}
}
}
