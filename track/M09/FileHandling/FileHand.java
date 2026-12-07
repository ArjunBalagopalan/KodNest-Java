
import java.io.*;

public class FileHand {

    public static void main(String[] args) {
        String path1 = "E:\\input.txt";
        String path2 = "E:\\output.txt";

        FileReader fr = null;
        FileWriter fw = null;

        System.out.println("Succesfull File Reading and Writing.....");

        try {
            fr = new FileReader(path1);
            fw = new FileWriter(path2);

            int data;

            while ((data = fr.read()) != -1) {
                fw.write(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (fr != null) {
                    fr.close();
                }
                if (fw != null) {
                    fw.close();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
