import java.io.File;

public class HapusDirektori {
    public static void main(String[] args) {
        File folder = new File("folder_target");

        if (folder.exists() && folder.isDirectory()) {
        
            File[] daftarFile = folder.listFiles();

            if (daftarFile != null) {
                for (File file : daftarFile) {
                    boolean fileTerhapus = file.delete();
                    
                    if (fileTerhapus) {
                        System.out.println("File '" + file.getName() + "' berhasil dihapus.");
                    } else {
                        System.err.println("Gagal menghapus file: " + file.getName());
                    }
                }
            }

            boolean folderTerhapus = folder.delete(); 

            if (folderTerhapus) {
                System.out.println("\nDirektori '" + folder.getName() + "' berhasil dihapus sepenuhnya dari sistem.");
            } else {
                System.err.println("\nGagal menghapus direktori utama. Pastikan folder benar-benar kosong.");
            }
            
        } else {
            System.err.println("Direktori tidak ditemukan atau bukan sebuah folder!");
        }
    }
}