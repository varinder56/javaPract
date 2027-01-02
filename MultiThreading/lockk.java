import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class lockk {
    public static void main(String[] args) {
        BankAcc varAcc = new BankAcc();

        Runnable r = ()->{
            varAcc.getMoney(50);
        };

        Thread t1 = new Thread(r,"Tansaction A");
        Thread t2 = new Thread(r,"Transaction B");

        t1.start();
        t2.start();


    }
}

class BankAcc{
    private int balance = 500;

    private final Lock lock = new ReentrantLock();

    public void getMoney(int amount) {
        System.out.println(Thread.currentThread().getName()+" Attempting to withdraw.");

        //if(!lock.tryLock()){ System.out.println("Server busy transaction failed"); return;}
        //!It will try to acquire a lock. If already locked, it will simply give `false`.
        //! And if able to acquire the lock, it will give `true`. 
        try {
            if(!lock.tryLock(2000,TimeUnit.MILLISECONDS))
                { System.out.println(Thread.currentThread().getName()+" Server busy transaction failed"); return;}
            //!Will try to acquire a lock within a specific time. If able to acquire,
            //! give `true`. If not, give `false`. 
            if(amount <= balance){
                System.out.println(Thread.currentThread().getName()+" Proceeding with "+amount);
                try {
                    Thread.sleep(3000);
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
                balance -= amount;
                System.out.println(Thread.currentThread().getName()+" Transaction successful. Remaining balance : "+balance);
            }
            else
            {
                System.out.println(Thread.currentThread().getName()+" Insufficient balance");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            Thread.currentThread().interrupt();
        }
        finally{
            lock.unlock();
        }
    }

}
/* class BankAcc{
    private int balance = 500;

    public synchronized void getMoney(int amount) {
        System.out.println(Thread.currentThread().getName()+" Attempting to withdraw.");

        if(amount <= balance){
            System.out.println(Thread.currentThread().getName()+" Proceeding with "+amount);
            try {
                Thread.sleep(3000);
                ///!Now there is a problem. Suppose a transaction operation is
                ///!  stuck between, and it doesn't succeed and also doesn't fail. Then it will never be completed,
                ///!  and the next transaction will be waiting for it, so it's a major problem with the `synchronized` keyword. 
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
            balance -= amount;
            System.out.println(Thread.currentThread().getName()+" Transaction successful. Remaining balance : "+balance);
        }
        else
        {
            System.out.println(Thread.currentThread().getName()+" Insufficient balance");
        }
    }

} */