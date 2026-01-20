package Stack;
import java.util.*;

public class StackPract {
public static void main(String[] args) {
	Stack<Integer> s=new Stack<>();
	s.push(10);
	s.push(20);
	s.push(15);
	s.push(30);
	
	System.out.println(s);
	
	s.peek();
	s.pop();
	s.isEmpty();
	System.out.println(s);
	
	Stack s1=new Stack();
	s1.push("Avi");
	s1.push(90);
	s1.push(false);
	s1.push("Avi");
	s1.push(12.0);
	System.out.println(s1);
	
	s1.pop();
	System.out.println(s1.peek());
	
	s1.isEmpty();
	System.out.println(s1);
	
	System.out.println(s1.search("Avi"));//give from top(1st time it comes)
}
}
