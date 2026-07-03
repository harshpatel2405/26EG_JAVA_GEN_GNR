import java.io.File;
import java.io.IOException;

public class FileClass {
    public static void main(String[] args) {
        try {

            File f1 = new File("data.txt");

            if (f1.createNewFile()) {
                System.out.println("New File Created Successfullyy..");
            } else {
                System.out.println("File is not created");
            }

            if (f1.exists()) {
                System.out.println("File Already Existst");
            } else {
                System.out.println("File does not exists");
            }

            // * file info
            System.out.println(f1.canRead());
            System.out.println(f1.canWrite());
            System.out.println(f1.getAbsolutePath());
            System.out.println(f1.getName());

            f1.delete();
            if (f1.exists()) {
                System.out.println("File Already Existst");
            } else {
                System.out.println("File does not exists");
            }
        } catch (IOException e) {
            System.out.println("IOException : " + e.getMessage());
        }
    }
}