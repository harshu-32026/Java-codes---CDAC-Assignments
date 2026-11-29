package Day1;

public class QS4 extends Thread {

	public static void main(String[] args) {

	

		        Shared obj = new Shared();

		        Thread t1 = new Thread(() -> {
		            obj.waitMethod();
		        });

		        t1.start();

		        try {
		            Thread.sleep(2000);
		        }
		        catch(Exception e) {}

		        obj.notifyMethod();
		        
		        try {
		            Thread.sleep(2000);
		        }
		        catch(Exception e) {}
		
		        obj.AllnotifyMethod();
	}

}
