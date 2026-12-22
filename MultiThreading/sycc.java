class myThread extends  Thread{
    private Counter counter;

    myThread(Counter counter){
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 1000; i++) {
            counter.incre();
        }
    }
}


public class sycc {
    public static void main(String[] args) throws InterruptedException {
       Counter counter = new Counter();

       Thread t1 = new myThread(counter);
       Thread t2 = new myThread(counter);
       Thread t3 = new myThread(counter);

       t1.start();
       t2.start();
       t3.start();

       t1.join();
       t2.join();
       t3.join();

       System.out.println(counter.getCount());
    }
}




class Counter{
    private int count = 0;

    // public void incre() {
    //     count++;
    // }
    //In this method, there is a problem: it may not give the exact count, the valid count. Because, suppose now the counter variable is at 26, both the threads can read 26 and increment to 27, but it should be 28 because two threads are incremented.
    //It should be synchronized. We can make the whole method synchronized as given below. 

    // public synchronized void incre() {
    //     count++;
    // }

    public void incre() {
        synchronized(this){
            count++;
        }
    }
    //Can make only a specific part of the method be synchronized,
    // where our method doesn't feel the need to make the whole method synchronized. 

    public int getCount(){
        return count;
    }
}