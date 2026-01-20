//An employee ID should be set only once and 
//should not be changed later
package encapsulation;

public class Task7 {

	    private final int empId; // final → cannot change

	    // Constructor (ID set only once)
	    public Task7(int empId) {
	        this.empId = empId;
	    }

	    // Only getter (read-only)
	    public int getEmpId() {
	        return empId;
	    }

	    public static void main(String[] args) {

	    	Task7 e = new Task7(101);
	    
	        System.out.println(e.getEmpId());  // 101
	    }
	}


