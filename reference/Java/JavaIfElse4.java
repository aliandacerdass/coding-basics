import java.util.Scanner;

public class JavaIfElse4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Makine sicakligini girin: ");
        int sicaklik = scanner.nextInt();

        // Kosullar parantez () icine, islemler suslu parantez {} icine yazilir.
        if (sicaklik >= 85) {
            System.out.println("KRITIK UYARI: Sicaklik " + sicaklik + " derece! Sistem durdurulmali.");
        } 
        else if (sicaklik > 50 && sicaklik < 85) { // && isareti 'VE' demektir. || 'VEYA' demektir.
            System.out.println("BILGI: Sicaklik " + sicaklik + " derece. Normal operasyon sinirlarinda.");
        } 
        else {
            System.out.println("BILGI: Sicaklik cok dusuk. Isinma bekleniyor.");
        }

        scanner.close();
    }
}
