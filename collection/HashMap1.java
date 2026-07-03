import java.util.HashMap;

public class HashMap1 {
    public static void main(String[] args) {
        HashMap<Integer, String> hs = new HashMap<>();

        hs.put(101, "Shyam");
        hs.put(105, "Kanha");
        hs.put(102, "Madhav");
        hs.put(104, "Keshav");
        hs.put(103, "Krishna");

        System.out.println(hs);
        System.out.println(hs.get(101));

        hs.put(102, "Banke Bihari");
        System.out.println(hs);

        System.out.println(hs.keySet());

        for (Integer key : hs.keySet()) {
            // System.out.println(key);
            System.out.println(hs.get(key));
        }

        hs.remove(102);
        System.out.println(hs);

        hs.remove(101, "Shyam");
        System.out.println(hs);
    }
}

