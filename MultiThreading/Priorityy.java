public class Priorityy {
    public static void main(String[] args) {
        Runnable r = ()->{
            for(int i=0; i<100;i++)
            {
                System.out.println(Thread.currentThread().getName()+" "+Thread.currentThread().getPriority()+"  count"+i);
            }
        };


        Thread t1 = new Thread(r,"Thread H");
        Thread t2 = new Thread(r,"Thread M");
        Thread t3 = new Thread(r,"Thread L");
        Thread t4 = new Thread(r,"Thread S");

        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);
        t3.setPriority(Thread.NORM_PRIORITY);
        t4.setPriority(3);

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        t1.interrupt();
    }
}