package OopsFundamental;

public class CustomerChaining {
	int id;
	String cname;
	String address;

	//constructor to initialize the variables 
	CustomerChaining(int id){
		this.id=id;
		
	}
	CustomerChaining(int id,String cname){
		this(id);
		this.cname=cname;	
	}

	CustomerChaining(int id,String cname,String address){
		this(id,cname);
		this.address=address;
		
	}
	public static void main(String[] args) {
		CustomerChaining c=new CustomerChaining (101);
		CustomerChaining c1=new CustomerChaining(101,"dinga");
		CustomerChaining c2=new CustomerChaining(101,"dinga","xyz123");
		System.out.println(c.id);
		System.out.println(c.cname);
		System.out.println(c.address);
		
		System.out.println(" ");
		System.out.println(c1.cname);
		System.out.println(c2.address);
	}
}
