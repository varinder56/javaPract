import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Fairness {
    private final Lock lock = new ReentrantLock(true);//! It will maintain the order and fairly give the chance to whoever comes first. 
    //! First chance will be given to the thread which requests first. Starting a thread doesn't mean it requests first. 

    public void accessResource(){
        lock.lock();
        try {
            System.out.println(Thread.currentThread().getName()+" Acquired The Lock");
            Thread.sleep(2000);
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
        finally{
            System.out.println(Thread.currentThread().getName()+" release the lock");
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        Fairness exp = new Fairness();

        Runnable task = ()->{
             exp.accessResource();
        };

        Thread t1 = new Thread(task,"Thread 1");
        Thread t2 = new Thread(task,"Thread 2");
        Thread t3 = new Thread(task,"Thread 3");

        t1.start();
        t2.start();
        t3.start();

        //! The above order is not guaranteed. Suppose `t1`, `t2`, `t3` start one by one, and `t2` requests first. Then, if fairness is true, `t2` will get a chance, but if it is not set to true, if `t2` gets the request first, it may or may not get a chance. 
    }
}