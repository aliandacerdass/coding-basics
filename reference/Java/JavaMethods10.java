public class JavaMethods10 {
    // Java'da bagimsiz fonksiyonlar olamaz, hepsi bir sinifin icinde "Metot" olarak tanimlanir.
    // main statik oldugu icin, yardimci metodu da statik tanimliyoruz.
    public static int krizAnalizi(int sicaklik) {
        if (sicaklik >= 85) {
            System.out.println(" -> KRITIK: Sicaklik " + sicaklik + "! Acil durum protokolu baslatiliyor.");
            return 1; // Kriz var
        } else {
            System.out.println(" -> BILGI: Sicaklik " + sicaklik + ". Normal operasyon.");
            return 0; // Kriz yok
        }
    }

    public static void main(String[] args) {
        int anlikDeger1 = 45;
        int anlikDeger2 = 90;

        System.out.println("1. Kontrol:");
        int durum1 = krizAnalizi(anlikDeger1);

        System.out.println("2. Kontrol:");
        int durum2 = krizAnalizi(anlikDeger2);
    }
}
