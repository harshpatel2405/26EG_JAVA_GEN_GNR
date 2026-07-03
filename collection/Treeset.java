import java.util.Iterator;
import java.util.TreeSet;

public class Treeset {
    public static void main(String[] args) {
         TreeSet<Integer> fruits =  new TreeSet<>();


        // * add
        fruits.add(30);
        fruits.add(40);
        fruits.add(60);
        fruits.add(80);
        fruits.add(100);
        fruits.add(10);
        System.out.println(fruits);


        // * read
        System.out.println(fruits.contains(10));
        System.out.println(fruits.size());
        System.out.println(fruits.isEmpty());

        // * remove 
        fruits.remove(50);
        System.out.println(fruits);

        Iterator<Integer> lt = fruits.iterator();
        while(lt.hasNext())
        {
            System.out.print(lt.next() + "\t");
        }

        for(Integer s : fruits)
        {
            System.out.print(s + "\t");
        }

        // * other imp methods
        System.out.println(fruits.first());
        System.out.println(fruits.last());
        
        System.out.println(fruits.higher(20));
        System.out.println(fruits.lower(20));
    }
}
