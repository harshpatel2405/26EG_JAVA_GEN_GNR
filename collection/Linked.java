import java.util.Iterator;
import java.util.LinkedList;

public class Linked {
    public static void main(String[] args) {
        LinkedList<Integer> LL = new LinkedList<>();

        LL.add(10);
        LL.add(20);
        LL.add(30);
        System.out.println(LL);
        
        LL.addFirst(89);
        System.out.println(LL);
        
        LL.addLast(12);
        System.out.println(LL);
        
        LL.add(2, 44);
        System.out.println(LL);
        
        System.out.println(LL.get(1));
        System.out.println(LL.getFirst());
        System.out.println(LL.getLast());
        
        
        LL.remove();
        System.out.println(LL);
        
        LL.remove(1);
        System.out.println(LL);
        
        LL.removeFirst();
        System.out.println(LL);
        
        LL.removeLast();
        System.out.println(LL);

        Iterator <Integer> lt2 = LL.iterator();
        while(lt2.hasNext())
        {
            System.out.print(lt2.next()+"\t");
        }

    }
}