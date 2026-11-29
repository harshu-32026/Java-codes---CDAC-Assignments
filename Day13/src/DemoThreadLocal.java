package Day1;

public class DemoThreadLocal extends Thread {

//	static ThreadLocal<Integer> local =
//            new ThreadLocal<>();
//
//    public void run() {
//
//        local.set((int)(Math.random() * 100));
//
//        System.out.println(
//            Thread.currentThread().getName()
//            + " = "
//            + local.get()
//        );
//    }
    
    
   
    static ThreadLocal<String> user =
            new ThreadLocal<>();

    String name;

    DemoThreadLocal(String name) {
        this.name = name;
    }

    public void run() {

        user.set(name);

        System.out.println(
            Thread.currentThread().getName()
            + " User = "
            + user.get()
        );
    }

}
