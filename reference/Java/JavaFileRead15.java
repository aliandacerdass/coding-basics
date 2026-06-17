import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class JavaFileRead15 {
    public static void main(String[] args) {
        // BufferedReader, dosyalari satir satir verimli bir sekilde okumayi saglar.
        
        try (FileReader fileReader = new FileReader("rapor.txt");
             BufferedReader bufferedReader = new BufferedReader(fileReader)) {
            
            System.out.println("--- RAPOR DOSYASI OKUNUYOR ---\n");
            
            String satir;
            // readline() dosya sonuna gelindiginde null dondurur
            while ((satir = bufferedReader.readLine()) != null) {
                System.out.println(satir);
            }
            
            System.out.println("\n--- DOSYA OKUMA TAMAMLANDI ---");
            
        } catch (IOException e) {
            System.out.println("Hata: Dosya okunurken bir sorun olustu! (Once yazma programini calistirin)");
        }
    }
}
