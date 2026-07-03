import java.util.TreeMap;

public class TreeMap1 {
    public static void main(String[] args) {
        TreeMap<Integer, String> tm = new TreeMap<>();

        tm.put(1, "Harsh");
        tm.put(3, "Vasu");
        tm.put(2, "Dev");
        tm.put(4, "Krishna");
        System.out.println(tm);
        
        tm.put(1,"Ram");
        System.out.println(tm);
        
        tm.remove(1);
        System.out.println(tm);
    }
}
