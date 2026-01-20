package has_A_Relation;

public class Task1 {
private String company;

public String getCompany() {
	return company;
}

public void setCompany(String company) {
	this.company = company;
}

private Task1Engine t=new Task1Engine();
public Task1Engine getEngine() {
	return t;
}
}
