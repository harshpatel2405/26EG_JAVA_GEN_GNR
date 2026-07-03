import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Buffer {
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("bfw.txt");
            BufferedWriter bw = new BufferedWriter(fw);

            String str = "Demo String";
            char buff[] = { 'J', 'a', 'v', 'a' };
            bw.write('c');
            bw.write(str);
            bw.write(buff);
            bw.write(str, 3, 6);
            bw.write(buff, 1, 2);
            
            // * it will get the data at that point
            bw.flush();


            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}