import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class CheckedExceptionExample {
    public static void main(String...a) {

        try {
            FileReader file = new FileReader("Nonexistentfile.txt");
            BufferedReader fileInput = new BufferedReader(file);
        } catch(FileNotFoundException e){
            System.out.println("File not found");
        }
    }
}
