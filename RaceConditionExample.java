/*
Q9: Briefly explain 'Race Condition' in multithreading. Write a short program
 that uses a synchronized block or method to safely access shared data between multiple threads.
*/

/*
A race condition occurs when multiple threads access and modify 
shared data at the same time, and the final result depends on the order in which the threads execute.
For example, if two threads increment a shared counter simultaneously,
 one update may be lost because both threads might read the same old value before either writes the new value.
*/

class Counter {
    int count = 0;

    // Synchronized method ensures safe access
    synchronized void increment() {
        count++;
    }
}

public class RaceConditionExample {
    public static void main(String[] args)
            throws InterruptedException {

        Counter c = new Counter();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++)
                c.increment();
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++)
                c.increment();
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Count: " + c.count);
    }
}