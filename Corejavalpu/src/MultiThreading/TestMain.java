package MultiThreading;

public class TestMain {
public static void main(String[] args) throws InterruptedException {
	Test t1=new Test();
	Test t2=new Test();
	Thread t=new Thread(t1);
	Thread tt=new Thread(t2);
	t.run(); //in this case thread nhi banega
	//without start u can't create thread
	t.start(); //create new thread and call run method implicitly
	t.join();
	t.sleep(1500);//1.5 sec
	System.out.println("hello main");
	tt.start();
}
}
