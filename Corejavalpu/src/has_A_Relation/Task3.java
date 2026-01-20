//3.	A Computer has CPU and RAM. Both components should be initialized 
//as soon as the computer object is created

package has_A_Relation;

public class Task3 {
private String company;

public Task3 setCompany(String company) {
	this.company = company;
	return this;
}
public String getCompany() {
	return company;
}
//CPU
private Cpu c=new Cpu("intel i7");

public Cpu getCpu() {
	return c;
}
//RAM
private Ram r=new Ram(16);

public Ram getRam() {
	return r;
}

}
