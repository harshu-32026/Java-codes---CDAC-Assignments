package Day1;

public class SametaskRunnable implements Runnable {
            public void run() {
            	  String name = Thread.currentThread().getName();
            	  
            	  System.out.println("hello "+name );
            }
}
