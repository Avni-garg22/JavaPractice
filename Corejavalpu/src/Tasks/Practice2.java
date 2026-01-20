package Tasks;

public class Practice2 {
public static void main(String[] args) {
	int price=1000;
	boolean premiumMember=true;
	
	boolean check=(price>3000 && premiumMember);
	System.out.println(check?"20% Discount":" No discount");
	System.out.println(check?price-(price*20/100):price);
}
}
