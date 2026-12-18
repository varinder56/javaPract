class MyClass2 implements Runnable{
    @Override
    public void run() {
        for(int i=0;i<10;i++)
        {
            System.out.print(i+" ");
        }
    }
}

public class ThreadLambda  {
    public static void main(String[] args) {
        
       // Here, directly giving the work to the  interface without implementing it 
        Runnable r = () -> {
            for (int i = 0; i < 10; i++) {
                System.out.print(i + " ");
            }
        };




        // This is an anonymous inner class. Here, we are not creating a lambda
        // function.
        // We are just creating an anonymous class for the `Runnable` interface.
        // and we can implement as many functions. A lambda function only gives
        // implementation to
        // its one function, which is under the functional interface.
        Runnable myClass = new Runnable() {
            public void run() {
                for (int i = 0; i < 10; i++) {
                    System.out.print(i + " ");
                }
            }
        };

        MyClass2 myClass2 = new  MyClass2();

        Thread t = new Thread(r);
        t.run();
        Thread t2 = new Thread(myClass);
        t2.run();
        Thread t3 = new Thread(myClass2);
        t3.run();
    }
}