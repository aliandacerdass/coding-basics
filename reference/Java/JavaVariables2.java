public class JavaVariables2 {
    public static void main(String[] args) {
        // Java statik tiplidir (Static Typing). Degisken tanimlanirken tipi mutlaka belirtilmelidir.
        
        int number = 15;        // int: Sadece tam sayilari tutar. 4 byte
        int yas = 25;           // Java'da 'unsigned int' yoktur. Butun sayi tipleri isaretlidir (signed).
        short kucukSayi = 32000; // short: 2 byte
        long buyukSayi = 2000000000L; // long: 8 byte. Sonuna L konularak long oldugu belirtilir.
        long cokBuyukSayi = 9000000000000000000L;
        
        float numberF = 9.99f;  // float: Ondalikli sayilari tutar. 4 byte. Sonuna f konulmasi zorunludur.
        double numberD = 9.999999; // double: 8 byte. Cift duyarlikli ondalikli sayi tutar.
        double cokHassasPi = 3.141592653589793238; // Java'da long double yerine double kullanilir (8 byte).
        
        char harf = 'A';        // char: Tek bir karakter tutar. Tek tirnak ('') kullanilir. 2 byte (Unicode destekler).
        String name = "Andac";  // String: Metin dizileri icin hazir siniftir. Cift tirnak ("") kullanilir.
        
        System.out.println("--- TAM SAYILAR ---");
        System.out.println("Short int degeri: " + kucukSayi);
        System.out.println("Int degeri: " + number);
        System.out.println("Yas degeri: " + yas);
        System.out.println("Long int degeri: " + buyukSayi);
        System.out.println("Long long int degeri: " + cokBuyukSayi);

        System.out.println("\n--- ONDALIKLI SAYILAR ---");
        System.out.println("Float degeri: " + numberF);
        System.out.println("Double degeri: " + numberD);
        System.out.println("Cok hassas Pi degeri: " + cokHassasPi);

        System.out.println("\n--- DIGER TIPLER ---");
        System.out.println("Char (Karakter) degeri: " + harf);
        System.out.println("Isim: " + name);
        
        System.out.println("Hello World");
    }
}
