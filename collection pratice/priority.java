import java.util.Comparator;
import java.util.PriorityQueue;

public class priority {
    public static void main(String[] args) {
        //PriorityQueue<Integer> pq = new PriorityQueue<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        pq.add(83);
        pq.add(23);
        pq.add(45);
        pq.add(12);
        pq.add(67);
        pq.offer(34);
        pq.offer(78);
        System.out.println(pq);
        System.out.println(pq.peek());

    }
}
