package Day1;

public class QS5 extends Thread {
	public static void main(String[] args) {
		
		
//		DemoThreadLocal t1 = new DemoThreadLocal();
//		DemoThreadLocal t2 = new DemoThreadLocal();
//		DemoThreadLocal t3 = new DemoThreadLocal();
//
//	        t1.start();
//	        t2.start();
//	        t3.start();
	        
	        
//	        new DemoThreadLocal("Harshada").start();
//	        new DemoThreadLocal("Riya").start();
//	        new DemoThreadLocal("Teja").start();
	        
	        
	        
	        Counter c = new Counter();

	        Thread a1 = new Thread(() -> c.increment());
	        Thread a2 = new Thread(() -> c.increment());
	        
	       a1.start();
	       a2.start();

	}
}
