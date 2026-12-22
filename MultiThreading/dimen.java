public class dimen {
    public static void main(String[] args) {
        Runnable r = () -> {
            while (true) {
                System.out.println("I will run until infinity. except if I am not set to daemon s");
            }
        };

        Thread t1 = new Thread(r);

        t1.setDaemon(true); // If we set `daemon` to `true`, this loop will not run infinitely because when the `main` method is complete,
        //  the JVM stops because `main` is done. It ignores the daemon threads. 

        //So, JVM will only run the few statements. When the `main` is done, it stops. 
        //If we do not set it to the daemon, if it is a user Thread 
        //Then this loop will run infinitely because `main` has done its work, but the JVM will wait for the user thread to complete, which will never complete. 


        //Daemon threads are background threads. The JVM will ignore them and only wait for the main thread and user threads. 
        //Common examples for the daemon threads are the garbage collector, etc. We can set any user thread to a daemon also. 
        t1.start();

        
    }
}