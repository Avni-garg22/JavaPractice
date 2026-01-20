package DecisionMaking;

public class NestedIf {
public static void main(String[] args) {
	int roll=110;
	int reg =11;
	
	if(roll>100) {
		if(reg<10)
			System.out.println("Nested hai");
		// System.out.println("ok!"); as if-else will execute direct...no statement inbetween
		else
			System.out.println("sahi hai");
		 System.out.println("ok!"); //out of ifelse
		
	}
	if(roll==110) {
		if(reg==11)
			System.out.println("wahh!");
	}
}
}
