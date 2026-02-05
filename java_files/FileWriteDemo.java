import java.io.FileWriter;
import java.io.IOException;

public class FileWriteDemo {

    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("sample.txt");
            fw.write("Hello Java File Handling");
            fw.close();
            System.out.println("Data written to file");
        }
        catch (IOException e) {
            System.out.println("File error");
        }
    }
}
