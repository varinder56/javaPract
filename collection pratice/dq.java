import java.util.ArrayDeque;
public class dq {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        deque.add(23);
        System.out.println(deque.offer(12));
        System.out.println(deque.offerFirst(89));
        System.out.println(deque.offerLast(79));
        System.out.println(deque);

        System.out.println(deque.peekFirst());
        System.out.println(deque.peekLast());
        System.out.println(deque.peek());
        System.out.println(deque.pollFirst());
        System.out.println(deque.add(45));
       
        System.out.println(deque);
       
    }
}
