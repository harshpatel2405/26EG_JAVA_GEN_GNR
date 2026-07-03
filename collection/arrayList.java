import java.util.ArrayList;
import java.util.Collections;

public class arrayList {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<>();

        // * add(object)
        al.add("Java");
        al.add("Python");
        al.add("SQL");
        al.add("React JS");
        al.add("Node JS");
        System.out.println(al);

        // * add(index, element)
        al.add(1, "C++");
        System.out.println(al);

        // * get(index)
        System.out.println(al.get(0));

        // * set(index , newValue)
        al.set(1, "Ruby");
        System.out.println(al);

        // *remove (index)
        al.remove(2);
        System.out.println(al);

        // * remove(object)
        al.remove("Ruby");
        System.out.println(al);

        // * size
        System.out.println(al.size());

        Collections.sort(al);
        System.out.println(al);

    }
}
