import java.io.FileWriter;
import java.io.IOException;

public class FileWriterClass {
    public static void main(String[] args) {
        try {
            // * append mode
            // FileWriter fw = new FileWriter("fw.txt", true);
            // * write mode
            FileWriter fw = new FileWriter("fw.txt");

            fw.write('c');
            fw.write("\nThis is a string");

            // char [] str = new char[20];
            char[] str = { 'J', 'a', 'v', 'a' };
            fw.write(str);

            String name  = "Raghunandan";
            fw.write(name , 3, 6);

            fw.write(str, 1, 2);

            fw.close();
        } catch (IOException e) {
            System.out.println("IOException : " + e.getMessage());
        }
    }
}
