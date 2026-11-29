package Day1;

public class User1 extends Thread  {
    public void print() {
    	for( int i =0; i<10; i++) {
    		System.out.println(" User 1 = " + i);
    		Thread.yield();
    	}
    	
//    	try {
//			Thread.sleep(10);
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
    }
    
    
    public void run() {
    	print();
    	}
    
}
