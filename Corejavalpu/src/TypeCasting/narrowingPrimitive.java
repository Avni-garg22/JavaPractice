package TypeCasting;

public class narrowingPrimitive {
public static void main(String[] args) {
	//narrowing larger to smaller
	
	//int to byte explicitly
	int a=10;
	byte b=(byte) a;
	System.out.println(b);
	
	//double to int
	double d=20.0;
	int i= (int)d;
	System.out.println(i);
	
	//doube to float
	double l=100;
	float f=(float) l;
	System.out.println(f);
	
	//int to char
	int k=99;
	char c=(char) k;
	System.out.println(c);
	
	//float to long
	float q=10;
	long w=(long) q;
	System.out.println(w);
	
	//float to short
	float e= 67;
	short r=(short) e;
	System.out.println(r);
	
	//long to short
	long t=8000000;
	short y=(short) t;
	System.out.println(y);
	
	//long to byte
	long u=89000;
	byte o=(byte) u;
	System.out.println(o);
    
	
}
}
