public class JavaReferences8 {
    // Ilkel tipler (Primitive types: int, float, double vb.) pass-by-value ile iletilir
    public static void degerDegistir(int sayi) {
        sayi = 2500;
        System.out.println("Metod icindeki deger: " + sayi);
    }

    // Referans tipler (Reference types: Array, Object vb.) referans kopyasi olarak iletilir
    public static void diziDegistir(int[] dizi) {
        dizi[0] = 999; // Disaridaki asil diziyi etkiler!
        System.out.println("Metod icindeki dizi ilk elemani: " + dizi[0]);
    }

    public static void main(String[] args) {
        // 1. Primitive Degisken (Deger Tipli)
        int makineHizi = 1500;
        System.out.println("1. Baslangic degeri: " + makineHizi);
        degerDegistir(makineHizi);
        System.out.println("2. Metod sonrasi deger: " + makineHizi + " (Degismedi!)");

        // 2. Reference Degisken (Referans Tipli)
        int[] isiSensorleri = {35, 42, 38};
        System.out.println("\n3. Dizi baslangic ilk eleman degeri: " + isiSensorleri[0]);
        diziDegistir(isiSensorleri);
        System.out.println("4. Metod sonrasi dizi ilk eleman degeri: " + isiSensorleri[0] + " (Degisti!)");
        
        // Java'da C'deki gibi dogrudan hafiza adresi aritmetigi yapan pointer'lar yoktur.
        // Tum nesne degiskenleri arka planda referans tutar ama guvenlik nedeniyle dogrudan adrese mudahale ettirilmez.
    }
}
