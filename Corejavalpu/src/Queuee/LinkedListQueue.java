package Queuee;
import java.util.*;

public class LinkedListQueue {
public static void main(String[] args) {
	Queue<Integer> q=new LinkedList<>();
	q.poll(); //poll will not throw error if queue is empty but remove will throw
	q.offer(10);
	q.add(12);
	q.offer(23);
	q.offer(89);
	System.out.println(q);
	System.out.println(q.peek()); //only retrieve
	
	System.out.println(q.remove()); //remove
	System.out.println(q.poll()); //remove an retrieve
	
	System.out.println(q);
	
	Queue q1=new LinkedList();
	q1.add("Avni");
	q1.add("Ai");
	q1.add("paalak");
	q1.offer(90);
	q1.offer(false);
	
	q1.remove();
	System.out.println(q1);
}
}
