import java.util.Scanner; // Kullanicidan veri almak icin Scanner sinifi gereklidir.

public class JavaScanner3 {
    public static void main(String[] args) {
        // Scanner nesnesi olusturuyoruz (System.in girdi akisini okumak icin)
        Scanner scanner = new Scanner(System.in);
        
        int sicaklik; // Degiskenimizi tanimliyoruz

        System.out.print("Makine sicaklik degerini girin: ");
        
        // Kullanicidan tam sayi aliyoruz
        sicaklik = scanner.nextInt(); 

        System.out.println("Kaydedilen sicaklik: " + sicaklik + " derece");
        
        // Kaynagı kapatmak iyi bir aliskanliktir
        scanner.close();
    }
}
