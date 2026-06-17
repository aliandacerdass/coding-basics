import java.util.Scanner;

public class JavaIfElse4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Makine sicakligini girin: ");
        int sicaklik = scanner.nextInt();

        // TODO: Asagidaki kosullari if-else if-else yapisiyla kurun:
        // 1. sicaklik >= 85 -> "KRITIK UYARI: Sicaklik X derece! Sistem durdurulmali."
        // 2. sicaklik 50 ile 85 arasindaysa (sinirlar dahil degil) -> "BILGI: Sicaklik X derece. Normal operasyon sinirlarinda."
        // 3. diger durumlarda -> "BILGI: Sicaklik cok dusuk. Isinma bekleniyor."

        scanner.close();
    }
}
