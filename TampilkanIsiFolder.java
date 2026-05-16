import java.io.File;

public class TampilkanIsiFolder {
    public static void main(String[] args) {
 
        File folder = new File(".");

        if (folder.exists() && folder.isDirectory()) {
            
            File[] daftarFile = folder.listFiles();

            System.out.println("Daftar file di dalam direktori '" + folder.getName() + "':");
            System.out.println("------------------------------------------------");

            if (daftarFile != null) {
                for (File file : daftarFile) {
                    System.out.println(file.getName());
                }
            }
            
        } else {
            System.err.println("Direktori tidak ditemukan atau bukan sebuah folder!");
        }
    }
}