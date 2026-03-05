import java.io.*;
//canRead
//canWrite
//isInvalid
//exists
//delete
//FileInputStream
//read()

public class Main {
    public static void main(String... args) {
        try{
            copyFile();
        } catch(IOException e) {
            System.out.println("neki error");
        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void copyFile() throws IOException, Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("unesi path do fajla kojeg zelis kopirati: ");
        String unosInputPath = reader.readLine();
        System.out.println("unesi path gdje zelis da  fajl bude");
        String unosOutputPath = reader.readLine();
        reader.close();
        File inputPath = new File(unosInputPath);
        File outputPath = new File(unosOutputPath);

        if((!inputPath.exists()) && (!inputPath.isFile())) {
            throw new Exception("nisi odabrao dobar path, ili file ne postoji...");
        }
        if(!inputPath.isHidden()) {
            throw new Exception("file koji si odabrao je sakriven...");
        }
        if(!inputPath.canRead()) {
            throw new Exception("aplikacija nema ovlasti pristupiti fileu...");
        }

        System.out.println(unosInputPath + unosOutputPath);

        FileInputStream in = new FileInputStream(inputPath);
        FileOutputStream out = new FileOutputStream(outputPath);
        int c;
        while((c = in.read()) != -1) {
            out.write(c);
        }
        in.close();
        out.close();
    }

}
