// class MyClass implements Runnable{
//     @Override
//     public void run() {
//         for(int i=0;i<10;i++)
//         {
//             System.out.print(i+" ");
//         }
//     }
// }

public class ThreadLambda {
    public static void main(String[] args) {
        // MyClass myClass = new MyClass();

        // Thread t = new Thread(myClass);

        Runnable myClass = () -> {
            for (int i = 0; i < 10; i++) {
                System.out.print(i + " ");
            }
        };

        Thread t = new Thread(myClass);
        t.run();
    }


    // public static void main(String[] args) {
      

    //     Runnable myClass = new Runnable () {
    //         public void run(){
    //             for (int i = 0; i < 10; i++) {
    //             System.out.print(i + " ");
    //         }
    //         }
    //     };
    //     //This is an anonymous inner class. Here, we are not creating a lambda function. 
    //     // We are just creating an anonymous class for the `Runnable` interface. 
    //     //  and we can implement as many functions. A lambda function only gives implementation to its one function, which is under the functional interface. 
    //     Thread t = new Thread(myClass);
    //     t.run();
    // }




}