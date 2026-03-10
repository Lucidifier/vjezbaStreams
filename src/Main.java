import java.io.*;
import java.util.Arrays;

public class Main {
    public static void main(String... args) {
        try{
            copyFile();
            System.out.println("file izrezan i kopiran...");
        } catch(IOException e) {
            System.out.println(e.getMessage());
            main();
        } catch(Exception e) {
            System.out.println(e.getMessage());
            main();
        }
    }

    public static void copyFile() throws IOException, Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("unesi path do fajla kojeg zelis kopirati: ");
        String unosInputPath = reader.readLine();
        File inputPath = new File(unosInputPath);
        if((!inputPath.exists()) || (!inputPath.isFile())) {
            throw new Exception("nisi odabrao dobar path, ili file ne postoji...");
        }
        if(inputPath.isDirectory()) {
            throw new Exception("ne mozes  kopirati direktorij...");
        }
        if(inputPath.isHidden()) {
            throw new Exception("file koji si odabrao je sakriven...");
        }
        if((!inputPath.canRead()) && (!inputPath.canWrite())) {
            throw new Exception("aplikacija nema ovlasti pristupiti fileu...");
        }

        System.out.println("unesi path gdje zelis da  fajl bude");
        String unosOutputPath = reader.readLine();


        //provjera je li unesen dobar output direktorij
        String[] poljeUnosa = unosOutputPath.split("\\\\");
        String[] novoPoljeUnosa = Arrays.copyOf(poljeUnosa, poljeUnosa.length -1);
        String outputPathProvjera = String.join("\\", novoPoljeUnosa);
        File outputPathProvjeraFile = new File(outputPathProvjera);
        if(!outputPathProvjeraFile.exists() ) {
            throw new Exception("nisi upisao dobar direktorij...");
        }
        //C:\Users\Prava Inteligencija\Desktop\testIn\asd.rtf
        //C:\Users\Prava Inteligencija\Desktop\testOut\asd.rtf

        File outputPath = new File(unosOutputPath);
        FileInputStream in = new FileInputStream(inputPath);
        FileOutputStream out = new FileOutputStream(outputPath);
        int c;
        while((c = in.read()) != -1) {
            out.write(c);
        }
        in.close();
        out.close();
        reader.close();

        if(outputPath.exists() && outputPath.isFile()) {
            inputPath.delete();
        }
    }
}
