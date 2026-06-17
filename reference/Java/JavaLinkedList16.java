// Dugum sinifini tanimliyoruz
class Dugum {
    int krizDerecesi;
    Dugum sonraki; // Sonraki dugumun referansini tutar

    public Dugum(int krizDerecesi) {
        this.krizDerecesi = krizDerecesi;
        this.sonraki = null;
    }
}

public class JavaLinkedList16 {
    private Dugum head = null;

    // Listenin en basina eleman ekleme
    public void basaEkle(int yeniKriz) {
        Dugum yeniDugum = new Dugum(yeniKriz);
        yeniDugum.sonraki = head;
        head = yeniDugum;
    }

    public void listeyiYazdir() {
        Dugum gecici = head;
        while (gecici != null) {
            System.out.println("Kriz Derecesi: " + gecici.krizDerecesi);
            gecici = gecici.sonraki;
        }
    }

    public static void main(String[] args) {
        JavaLinkedList16 liste = new JavaLinkedList16();

        // 1. Manuel Dugumleri olusturup bagliyoruz (C'deki malloc mantigi gibi)
        Dugum head = new Dugum(10);
        Dugum ikinci = new Dugum(50);
        Dugum ucuncu = new Dugum(90);

        head.sonraki = ikinci;
        ikinci.sonraki = ucuncu;
        
        liste.head = head;

        System.out.println("--- Manuel Bagli Liste ---");
        liste.listeyiYazdir();

        // 2. Metot kullanarak listenin basina ekliyoruz
        liste.basaEkle(5);
        System.out.println("\n--- Basa Ekleme Sonrasi Liste ---");
        liste.listeyiYazdir();
    }
}
