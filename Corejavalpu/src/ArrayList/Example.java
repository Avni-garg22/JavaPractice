package ArrayList;
import java.util.ArrayList;

public class Example {
public static void main(String[] args) {
	//creating non-generic type of ArrayList: KUCH BHI DAAL DO 
	ArrayList al=new ArrayList();
	al.add(10);
	al.add("Avi");
	al.add(8.90);
	al.add('p');
	al.add(true);
	System.out.println(al);
	
	ArrayList al2=new ArrayList();
	al2.add(15);
	//adding al collecton in al2 (one collection into other)
	al2.addAll(al);
	al2.add(15);
	System.out.println(al2);
	
	//using add(int index,Object o)
	al2.addAll(0,al);
	System.out.println(al2);
	
	ArrayList a3=new ArrayList();
	a3.add("woww");
	a3.add("avi");
	al2.addAll(3,a3);
	System.out.println(al2);
	
	for(Object o:a3) {
		System.out.println(o);
	}
	
	
	
}
}
