import java.util.HashSet;
import java.util.Iterator;

public class hashsetfile {
    public static void main(String[] args) {
        HashSet<String> fruits =  new HashSet<>();


        // * add
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Cherry");
        System.out.println(fruits);


        // * read
        System.out.println(fruits.contains("Cherry"));
        System.out.println(fruits.size());
        System.out.println(fruits.isEmpty());

        // * remove 
        fruits.remove("Apple");
        System.out.println(fruits);

        Iterator<String> lt = fruits.iterator();
        while(lt.hasNext())
        {
            System.out.print(lt.next() + "\t");
        }

        for(String s : fruits)
        {
            System.out.print(s + "\t");
        }
    }
}
// ceiling()
// floor()
// headSet()
// tailSet()
// descendingSet()
// pollFirst()
// pollLast()
