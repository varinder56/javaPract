import java.util.ArrayDeque;
public class dq {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        deque.add(23);
        System.out.println(deque.offer(12));
        System.out.println(deque.offerFirst(89));
        System.out.println(deque.offerLast(79));
        System.out.println(deque);
        System.out.println(deque.pop());
        System.out.println(deque);

        System.out.println(deque.peekFirst());
        System.out.println(deque.peekLast());
        System.out.println(deque.peek());
        System.out.println(deque.pollFirst());
        System.out.println(deque.add(45));
        deque.push(40);
        System.out.println(deque.peek());
       
        System.out.println(deque);
       
    }
}
//It can also be used as a stack. Same stack methods, like `.pop`, can be applied here. It is faster than the `Stack` class because it is unsynchronized, which uses thread overhead. 