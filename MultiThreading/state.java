public class state {
    public static void main(String[] args) throws InterruptedException {
        Runnable r = () -> {
            System.out.println(Thread.currentThread().getName());
            try{
                Thread.sleep(2000);
            }
            catch(InterruptedException e)
            {
                System.out.println(e);
            }
        };
        
        System.out.println(Thread.currentThread().getName());

        Thread t1 = new Thread(r);

        System.out.println(t1.getState());

        t1.start();

        System.out.println(t1.getState());

        Thread.sleep(200);

        System.out.println(t1.getState());

        t1.join();//Here, at this point, the main method will wait for the other threads, like t1, to complete their work. Then the main method will execute further.

        System.out.println(t1.getState());
        
    }
}