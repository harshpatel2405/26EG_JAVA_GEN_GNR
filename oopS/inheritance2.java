class Student {
    void study() {
        System.out.println("Student studies and studies bring good marks. ");
    }
}

class Marks extends Student {

    void efforts() {
        System.out.println("Marks bring good results with efforts. ");
    }
}

class Result extends Marks {
    void getTopper() {
        study();
        System.out.println("One can be a topper with good study and with efforts can get good marks. ");
    }
}

public class inheritance2 {
    public static void main(String[] args) {
        Result r = new Result(); // * manual memory allocation

        r.study();
        r.efforts();
        r.getTopper();
    }
}