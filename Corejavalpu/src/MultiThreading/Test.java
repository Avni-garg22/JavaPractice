package MultiThreading;

public class Test implements Runnable{
	//override the run method
	public void run() {
		System.out.println("Thread is running.....");
		System.out.println(Thread.currentThread().getName());
	//	for(int j=1;j<=5;j++) {
//			System.out.println(j);
//		}
	}

}
