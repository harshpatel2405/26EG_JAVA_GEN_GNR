import java.io.FileReader;
import java.io.IOException;

public class FileReaderClass {
    public static void main(String[] args) {
        try {

            FileReader fr = new FileReader("fw.txt");

            int ch;
            // ch = fr.read();
            // System.out.println(ch);

            int count = 0;
            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
                count++;
            }
            System.out.println("\nNUmber of Characters in file : " + count);

            fr.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}