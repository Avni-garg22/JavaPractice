//5.	A School has Principal. The principal should be 
//instantiated as soon as the school object is created.
package has_A_Relation;

public class Task5 {
	private String name;
	
	public Task5 setName(String name) {
		this.name=name;
		return this;
	}
	public String getName() {
		return name;
	}

	private Task5P p=new Task5P();
	public Task5P getP() {
		return p;
	}
	
	//principal class
	public class Task5P{
		private String pname;

		public String getPname() {
			return pname;
		}

		public Task5P setPname(String pname) {
			this.pname = pname;
			return this;
		}
		
	}
	

		public static void main(String[] args) {
			Task5 t=new Task5();
			System.out.println(t.setName("DAV PUBLIC SCHOOL").getName());
			System.out.println(t.getP().setPname("Madhuri").getPname());
		}
	}


