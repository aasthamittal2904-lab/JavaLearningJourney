package List;
import java.util.*;
public class LinkedListDemo {
    public static void main(String[] args){
        LinkedList<Integer> list=new LinkedList<>();

        //adding elements in list
        list.add(10);
        list.add(20);
        list.addLast(45);
        list.add(10);
        list.addFirst(65);

        //accessing elements
        System.out.println(list);

        //access its elements
        System.out.println(list.get(3));
        System.out.println(list.getFirst());
        System.out.println(list.getLast());

        //removing elements
//        System.out.println(list.remove(2));
//        System.out.println(list.removeFirst());
//        System.out.println(list.removeLast());
//        System.out.println(list.remove(1));


        System.out.println(list.contains(10));


        System.out.println(list.size());

        //clone
        LinkedList<Integer> b = (LinkedList<Integer>)list.clone();
        list.set(2,50);
        System.out.println(list);
        System.out.println(b);

        //clear
//        list.clear();
//        System.out.println(list);

        //transversing its elements
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        for (Integer num : list) {
            System.out.println(num);
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
