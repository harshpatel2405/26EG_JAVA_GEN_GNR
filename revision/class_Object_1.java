class Student {
    // * here initialised value will be same for all objects 
    int rollNo = 121;
    String name = "Ketan";
}

public class class_Object_1 {
    public static void main(String[] args) {
        Student s = new Student();
        // * here assigned values may differ for all objects
        // s.rollNo = 121;
        // s.name = "Ketan";

        System.out.println("Name : " + s.name);
        System.out.println("Roll Number : " + s.rollNo);
    }
}
