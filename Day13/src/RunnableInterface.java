package Day1;

public class RunnableInterface implements Runnable {
	int startFrom;
	
	 public RunnableInterface(int startFrom) {
		  this.startFrom= startFrom;
	 }
	 
	
     public void run() {
    	 try {
             while (startFrom > 0) {
                 System.out.println("Countdown: " + startFrom);
                 startFrom--;
                 // Pause for 1 second between each number
                 Thread.sleep(1000);
             }
             System.out.println("Countdown finished!");
         } catch (InterruptedException e) {
             System.out.println("Countdown was interrupted.");
         }
     }
}
