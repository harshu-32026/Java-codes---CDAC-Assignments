package Day1;

class Counter extends Thread {

    int count = 0;

    synchronized void increment() {
        count++;
        System.out.println(count);
    }
}