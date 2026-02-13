package Collections;
import java.util.*;

public class PriorityQueuePrac {
public static void main(String[] args) {
	PriorityQueue<Integer> pq = new PriorityQueue<>();
//Smallest first
	pq.add(40);
	pq.add(10);
	pq.add(20);

	while(!pq.isEmpty())
	    System.out.println(pq.poll());
	
//	poll() does two things at the same time:
//		Removes the element with highest priority
//		Returns that element
	
}
}
