
class Pen{
    public  synchronized  void  writeWithPenPaper(Paper paper){
        System.out.println(Thread.currentThread().getName()+" is using  Pen &  trying to get Paper");
        paper.finishWriting();
    }
    
    public synchronized void finishWriting(){
        System.out.println(Thread.currentThread().getName()+" finished using Pen & Paper");
    }
}

class Paper{
    public  synchronized  void  writeWithPaperPen(Pen pen){
        System.out.println(Thread.currentThread().getName()+" is using Paper & trying to get Pen");
        pen.finishWriting();
    }
    
    public synchronized void finishWriting(){
        System.out.println(Thread.currentThread().getName()+" finished using Paper & Pen");
    }
}

class Task1 implements Runnable{
    private Pen pen;
    private Paper paper;
    Task1(Paper paper, Pen pen){
        this.pen = pen;
        this.paper = paper;
    }
    @Override
    public void run(){
        pen.writeWithPenPaper(paper);
    }
}

class Task2 implements Runnable{
    private Pen pen;
    private Paper paper;
    Task2(Paper paper, Pen pen){
        this.pen = pen;
        this.paper = paper;
    }
    @Override
    public void run(){
        synchronized(pen){
            paper.writeWithPaperPen(pen);
        }
        //! The task 2 will only acquire the lock over Paper if it previously acquired the lock over Pen. 
    }
}
public class deadlockk {

    static Paper paper = new Paper();
    static Pen pen = new Pen();

    public static void main(String[] args) {
        Thread t1 = new Thread(new Task1(paper,pen),"Thread1");
        Thread t2 = new Thread(new Task2(paper,pen),"Thread2");
        
        t1.start();
        t2.start();
    }
}