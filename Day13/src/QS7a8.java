package Day1;

public class QS7a8 {

	public static void main(String[] args) {
		
		
		Thread t11 = new Thread(new Runnable() {

            @Override
            public void run() {
                for(int i = 1; i <= 5; i++) {
                    System.out.println("Thread 1 : " + i);
                }
            }
        });

        Thread t22 = new Thread(new Runnable() {

            @Override
            public void run() {
                for(int i = 1; i <= 5; i++) {
                    System.out.println("Thread 2 : " + i);
                }
            }
        });

        t11.start();
        t22.start();
		
		
		
		Thread t1 = new Thread(() -> {
            System.out.println("Thread 1 is running");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Thread 2 is running");
        });

        Thread t3 = new Thread(() -> {
            System.out.println("Thread 3 is running");
        });

        t1.start();
        t2.start();
        t3.start();

	}

}
