package Tasks;

public class taskOperator10 {
public static void main(String[] args) {
	
	int score=90;
	boolean time=true;
	boolean cheat=false;
	int bonus=10;
	
	boolean check=(score>100 && time && !cheat);
	System.out.println(check? score+=bonus : score);
	
}
}
