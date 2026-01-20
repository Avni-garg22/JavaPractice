package ObjectCreation;

public class HashCode {
   double id;
    String name;
    HashCode(double id,String name){
    	this.id=id;
    	this.name=name;
    }
    
    //override hasCode method:
    public int hashCode() { 
    	return (int)id+name.hashCode();  //took double id so type-casted it 
    }
	
	
	public static void main(String[] args) {
		HashCode h=new HashCode(101.1,"avu");
		HashCode h1=new HashCode(101.1,"avu");
		System.out.println(h1.hashCode());
		System.out.println(h.hashCode());
		System.out.println(h.hashCode()==h1.hashCode()); //but content is same it should return same so override
		
		//getClass method: 
		System.out.println(h.getClass()); //give full class name
		System.out.println(h1.getClass().getName());  
		System.out.println(h1.getClass().getModifiers()); //give no. of modifier
		System.out.println(h1.getClass().getSimpleName()); //give only class Name
		System.out.println(h1.getClass().getPackageName()); //give Package name
	}
}
