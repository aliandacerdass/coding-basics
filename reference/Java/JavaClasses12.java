// OtonomAjan sablonunu tanimliyoruz.
class OtonomAjan {
    int id;
    String isim;
    float anlikSicaklik;

    // Yapici Metot (Constructor) - Ajan olusturulurken ilk cagrilan yer
    public OtonomAjan(int id, String isim, float anlikSicaklik) {
        this.id = id;
        this.isim = isim;
        this.anlikSicaklik = anlikSicaklik;
    }

    public void bilgileriGoster() {
        System.out.println("Ajan ID: " + id + " | Isim: " + isim + " | Sicaklik: " + anlikSicaklik);
    }
}

public class JavaClasses12 {
    public static void main(String[] args) {
        // Siniftan nesneler (Ajanlar) uretiyoruz (new anahtar kelimesi ile)
        OtonomAjan ajan1 = new OtonomAjan(101, "Alfa-Gozcu", 45.5f);
        OtonomAjan ajan2 = new OtonomAjan(102, "Beta-Analiz", 60.2f);

        // Bilgileri ekrana basiyoruz
        ajan1.bilgileriGoster();
        ajan2.bilgileriGoster();
    }
}
