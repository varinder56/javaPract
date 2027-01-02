import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteL {
    private  final ReadWriteLock lock = new ReentrantReadWriteLock();

    private final Lock readLock = lock.readLock();
    private final Lock writeLock = lock.writeLock();

    private int count = 0;

    public void incre(){
        writeLock.lock();
        try {
            count++;
             System.out.println(Thread.currentThread().getName()+" increment Counter to "+count);
        }
        finally{
            writeLock.unlock();
        }
    }

    public void getCount(){
        readLock.lock();
        try {
            System.out.println(Thread.currentThread().getName()+" reads "+count);
            
        }
        finally{
            readLock.unlock();
        }
    }
    public static void main(String[] args) throws InterruptedException{
        
        ReadWriteL counter = new ReadWriteL();

        Runnable writeTask = ()->{
            for (int i = 0; i < 100; i++) {
                counter.incre();
            }
        };
        Runnable readTask = ()->{
            for (int i = 0; i < 200; i++) {
                counter.getCount();
            }
        };

        Thread w1 = new Thread(writeTask,"Writer1");
        Thread r1 = new Thread(readTask,"Reader1");
        Thread r2 = new Thread(readTask,"Reader2");

        w1.start();
        r1.start();
        r2.start();

        w1.join();
        r1.join();
        r2.join();

        counter.getCount();
    }
}