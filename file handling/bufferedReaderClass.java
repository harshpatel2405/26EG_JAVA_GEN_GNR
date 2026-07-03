import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class bufferedReaderClass {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("bfw.txt");
            BufferedReader br = new BufferedReader(fr);

            // int ch = br.read();
            // System.out.println((char)ch);

            // System.out.println(br.readLine());
            String line;
            while((line= br.readLine()) != null)
            {
                System.out.println(line);
            }

            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
