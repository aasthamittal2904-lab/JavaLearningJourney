package Queue;
import java.util.LinkedList;
import java.util.Queue;
public class QueueDemo {
    public static void main(String[] args){
        Queue <Integer> q= new LinkedList<>();
        q.add(23);
        q.add(34);
        q.add(45);
        q.add(56);
        q.offer(67);
        q.offer(78);

        System.out.println(q);

        q.remove();

        System.out.println(q);

        System.out.println(q.poll()); //removes and print that element
        System.out.println(q.peek());
        System.out.println(q.size());
        System.out.println(q.isEmpty());
        System.out.println(q.element());
    }
}
