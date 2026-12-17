import java.io.*;

public class FileWritePractice {
    public static void main(String[] args) {
        File file = new File("/storage/emulated/0/jabai/student.txt");
        try (FileWriter write = new FileWriter (file)) {
            write.write("Hello World");
        } catch (Exception e) {
            System.out.println("waley");
        }
    }
}
