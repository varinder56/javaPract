import java.util.LinkedList;
import java.util.Queue;
public class q {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(23);
        System.out.println(queue.peek());
        System.out.println(queue.poll());
        System.out.println(queue.add(45));
        System.out.println(queue.peek());
        System.out.println(queue.offer(12));
        System.out.println(queue);
        System.out.println(queue.element());
        System.out.println(queue.poll());
        System.out.println(queue.remove());


    }
}
    /*The `.offer` method is used when you want to add the element, 
    and it returns `true` or `false`, but the `
    .add` method returns `true` on success and throws an exception. 

    The `.poll` method retrieves and removes the head of the queue, or returns `null` if the queue is empty.The 
    `.remove` method removes, but throws an exception if the queue is empty. 

    The `.peek` method retrieves, but does not remove, the head of the queue, or returns `null` if the queue is empty.
The `.element` method retrieves, but does not remove, the head of the queue. It throws an exception if the queue is empty.
*/

