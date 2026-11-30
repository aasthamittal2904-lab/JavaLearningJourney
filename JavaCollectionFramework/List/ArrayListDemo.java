package List;
import java.util.*;
public class ArrayListDemo {
    public static void main(String[] args) {

        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(45);
        arr.add(78);
        arr.add(90);
        System.out.println(arr.get(0));
        arr.set(1, 32);
        System.out.println(arr);
        arr.remove(0);
        System.out.println(arr);
        System.out.println(arr.size());
        System.out.println(arr.contains(67));
        System.out.println(arr.indexOf(23));
        System.out.println(arr.isEmpty());
        // arr.clear();
        // System.out.println(arr);

        //Transversing
        for (int i = 0; i < arr.size(); i++) {
            System.out.println(arr.get(i));
        }

        for (Integer num : arr) {
            System.out.println(num);
        }
        Iterator<Integer> it = arr.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}