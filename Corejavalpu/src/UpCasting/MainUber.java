package UpCasting;
import java.util.*;

public class MainUber {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int Case=sc.nextInt();
	Uber u;
	
	switch(Case) {
	case 1: 
		Mini m=new Mini();
		 u=m;
		 m=(Mini)u;
		 u.price();
		 m.miniprice();
		break;
	case 2: 
		Sedan s=new Sedan();
		 u=s;
		 s=(Sedan)u;
		 u.price();
		 s.sedanprice();
		break;
		
	case 3: 
		Luxury l=new Luxury();
		 u=l;
		 u.price();
		 l.luxuryprice();
		break;
		
	}
	
}
}
