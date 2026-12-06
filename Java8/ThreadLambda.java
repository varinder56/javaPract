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
}