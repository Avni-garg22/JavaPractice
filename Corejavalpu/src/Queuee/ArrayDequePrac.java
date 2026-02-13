package Queuee;
import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;

public class ArrayDequePrac {
public static void main(String[] args) {
	Queue q=new ArrayDeque(2);
	q.add(10);
	q.add(10);
	q.add(20);
	q.add(30);
	System.out.println(q);
	
	Queue<Integer> q1=new ArrayBlockingQueue<>(2);
	q1.add(10);
	q1.add(10);
	q1.add(10);
	System.out.println(q1);
}
}
