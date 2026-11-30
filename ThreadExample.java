// Thread creation by extending Thread class
class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread class: " + i);
        }
    }
}

// Thread creation by implementing Runnable interface
class MyRunnable implements Runnable {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Runnable interface: " + i);
        }
    }
}

public class ThreadExample {
    public static void main(String[] args) {

        // Create first thread
        MyThread t1 = new MyThread();

        // Create second thread
        MyRunnable obj = new MyRunnable();
        Thread t2 = new Thread(obj);

        // Start both threads
        t1.start();
        t2.start();
    }
}