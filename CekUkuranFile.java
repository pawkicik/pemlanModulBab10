import java.io.File;

public class CekUkuranFile {
    public static void main(String[] args) {
        File file = new File("test.txt");

        if(file.exists() && file.isFile()){

            long bytes = file.length();
            long satuMegaByte = 1024 * 1024;

            System.out.println("Ukuran asli: " + bytes + " bytes");

            if (bytes < satuMegaByte){
                double ukuranKB = (double) bytes / 1024;
                System.out.printf("Ukuran file: %.2f KB\n", ukuranKB);
            } else {
                double ukuranMB = (double) bytes / satuMegaByte;
                System.out.printf("Ukuran file: %.2f KB\n", ukuranMB);
            } 

            } else {
                System.err.println("File tidak ditemukan!");
            }
        }
    }
    

