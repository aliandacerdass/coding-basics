import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class JavaFileWrite14 {
    public static void main(String[] args) {
        // Java'da dosya yazmak icin FileWriter ve PrintWriter siniflari yaygin kullanilir.
        // Hata olasiligina karsi try-catch bloklari kullanmak zorunludur (Checked Exception).
        
        // try-with-resources yapisi dosya acildiktan sonra otomatik kapanmasini saglar
        try (FileWriter fileWriter = new FileWriter("rapor.txt");
             PrintWriter printWriter = new PrintWriter(fileWriter)) {
            
            printWriter.println("--- GÜNLÜK SISTEM RAPORU ---");
            printWriter.println("Tarih: 01 Mayis 2026");
            printWriter.println("Durum: Tum sistemler normal operasyon sinirlarinda.");
            printWriter.printf("Ajan Sayisi: %d\n", 5);
            
            System.out.println("Veriler rapor.txt dosyasina basariyla kaydedildi.");
            
        } catch (IOException e) {
            System.out.println("Hata: Dosya yazilirken bir sorun olustu: " + e.getMessage());
        }
    }
}
