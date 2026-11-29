package Day1;

public class QS2 extends Thread {

	public static void main(String[] args) {
//		Assign same task and different task to multiple threads.  
		
		SametaskRunnable obj = new SametaskRunnable();
		
		Thread t1 = new Thread(obj,"Harshada");
		Thread t2 = new Thread(obj," Riya");
		Thread t3 = new Thread(obj," Rohit");
		
		
		 t1.start();
		 t2.start();
		 t3.start();
		
	}

}
