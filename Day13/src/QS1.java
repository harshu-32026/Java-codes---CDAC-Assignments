package Day1;

public class QS1 extends Thread implements Runnable {

	public static void main(String[] args) {
//		1. Create multiple threads using Thread class and Runnable interfaces. 
		
		
		
		User1  u1 = new User1();
		u1.start();
		
		User2  u2 = new User2();
		u2.start();
		System.out.println("this is start");

		
		
		try {
			u1.join();
			System.out.println("this is mid");
			u2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("this is end");
		
		
		
//		RunnableInterface r1 = new RunnableInterface(10);
//		
//	     Thread t = new Thread(r1);
//	     
//	     t.start();
		
	}

}
