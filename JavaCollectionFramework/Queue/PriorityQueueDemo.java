package Queue;
import java.util.Collections;
import java.util.PriorityQueue;
public class PriorityQueueDemo {
    public static void main(String[] args){
       // PriorityQueue<Integer> pq=new PriorityQueue<>();
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        pq.add(45);
        pq.add(34);
        pq.add(89);
        pq.offer(90);
        pq.offer(23);

        System.out.println(pq);

        System.out.println(pq.peek());
        System.out.println(pq.poll());
        System.out.println(pq.size());
        System.out.println(pq.isEmpty());
        System.out.println(pq.contains(90));
        pq.remove();
        System.out.println(pq);
        pq.clear();
        System.out.println(pq);
    }
}
