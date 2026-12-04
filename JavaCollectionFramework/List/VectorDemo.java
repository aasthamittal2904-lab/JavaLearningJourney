package List;
import java.util.Iterator;
import java.util.Vector;

public class VectorDemo {
    public static void main(String[] args){
        Vector<Integer> v = new Vector<>();

        //adding elements
        v.add(23);
        v.add(67);
        v.add(89);
        v.add(1,50);
        System.out.println(v);

        //getting elements
        System.out.println(v.get(0));
        System.out.println(v.set(2,99));

        System.out.println(v.size());

        System.out.println(v.capacity());

        //accessing element
        System.out.println(v.firstElement());
        System.out.println(v.lastElement());
        System.out.println(v.elementAt(3));
        System.out.println(v.indexOf(50));
        System.out.println(v.lastIndexOf(50));

        //clone
        Vector<Integer> b = (Vector<Integer>)v.clone();
        v.set(2,50);
        System.out.println(v);
        System.out.println(b);

        //transversing its elements
        for (int i = 0; i < v.size(); i++) {
            System.out.println(v.get(i));
        }

        for (Integer num : v) {
            System.out.println(num);
        }
        Iterator<Integer> it = v.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

       //removing elements
        v.remove(1);
        v.clear();
        System.out.println(v);
    }
}
