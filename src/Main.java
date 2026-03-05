import java.io.*;
//canRead
//canWrite
//isInvalid
//exists
//delete
//FileReader
//FileInputStream

public class Main {
    public static void main(String... args) {
        try{ copyFile();

        } catch(IOException e) {
            System.out.println("neispravan path");
        }
    }
    public static void copyFile() throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("unesi path do fajla kojeg zelis kopirati: ");
        String unosInputPath = reader.readLine();
        System.out.println("unesi path gdje zelis da  fajl bude");
        String unosOutputPath = reader.readLine();
        reader.close();

        File inputPath = new File(unosInputPath);
        File outputPath = new File(unosOutputPath);

        System.out.println(unosInputPath + unosOutputPath);




    }

}
