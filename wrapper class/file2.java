public class file2 {
    public static void main(String[] args) {
        
        //*  convert object into primtive
        int num = Integer.parseInt("789");
        System.out.println(num);
        
        // * value of -- converts primtive into object 
        Integer n1 = Integer.valueOf(789);
        System.out.println(n1);
        
        // * to string 
        String str = Integer.toString(789);
        System.out.println(str);

        // * compare 
        Integer a=1000, b = 1000;
        System.out.println(Integer.compare(a,b));

        // * equals 
        System.out.println(a.equals(b));
    }
}
