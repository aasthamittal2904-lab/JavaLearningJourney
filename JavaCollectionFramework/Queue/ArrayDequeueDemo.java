package Queue;
import java.util.ArrayDeque;
public class ArrayDequeueDemo {
    public static void main(String[] args){
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        ad.add(10);
        ad.addFirst(20);
        ad.addFirst(30);
        ad.addLast(50);
        ad.addLast(90);

        System.out.println(ad);

        System.out.println(ad.peek());
        System.out.println(ad.peekFirst());
        System.out.println(ad.peekLast());

        ad.remove();
        ad.removeFirst();
        ad.removeLast();
        System.out.println(ad);

        ad.offer(45);
        ad.offerFirst(78);
        ad.offerLast(89);

        System.out.println(ad );
    }
}
