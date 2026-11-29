package Day1;

class Shared extends Thread {

    synchronized void waitMethod() {

        try {
            System.out.println("Child Thread Waiting...");
            wait();

            System.out.println("Child Thread Resumed");
          
            wait();
            System.out.println("Child Thread Resumed");
            System.out.println("Child Thread Resumed");
            System.out.println("Child Thread Resumed");
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }

    synchronized void notifyMethod() {

        System.out.println("Main Thread Notifying...");
        notify();
    }
    
    
    synchronized void AllnotifyMethod() {

        System.out.println("Main Thread All Notifying...");
        notifyAll();
    }
}