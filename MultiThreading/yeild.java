public class yeild {
    public static void main(String[] args) {
        Runnable r = ()->{
            for (int i = 0; i < 5; i++) {
                System.out.println(Thread.currentThread().getName()+" is  running");
                Thread.yield();//This tells the scheduler to give a chance to the other thread.
                //  Also, the scheduler is free to ignore this. It's just a hint. 
            }
        };

        Thread t1 = new Thread(r);
        Thread t2 = new Thread(r);

        t1.start();
        t2.start();
    }
}