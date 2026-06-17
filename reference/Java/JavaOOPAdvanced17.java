// 1. Arayuz (Interface) Tanimlama
interface SarjEdilebilir {
    void sarjEt(); // Govdesiz metot (implements eden siniflar dolduracak)
}

// 2. Soyut Sinif (Abstract Class) Tanimlama
abstract class OtonomSistem {
    String model;
    int bataryaSeviyesi;

    public OtonomSistem(String model, int bataryaSeviyesi) {
        this.model = model;
        this.bataryaSeviyesi = bataryaSeviyesi;
    }

    // Soyut Metot: Alt siniflar bu metodu ezmek (override) zorundadir.
    public abstract void goreveBasla();

    // Normal Metot: Alt siniflar tarafindan dogrudan kullanilabilir.
    public void durumGoster() {
        System.out.println("Model: " + model + " | Batarya: %" + bataryaSeviyesi);
    }
}

// 3. Kalitim (Inheritance - extends) ve Arayuz Uygulama (implements)
class TemizlikBotu extends OtonomSistem implements SarjEdilebilir {
    int hazneKapasitesi;

    public TemizlikBotu(String model, int bataryaSeviyesi, int hazneKapasitesi) {
        super(model, bataryaSeviyesi); // Ust sinifin yapici metodunu cagirma
        this.hazneKapasitesi = hazneKapasitesi;
    }

    // Metot Ezme (Override)
    @Override
    public void goreveBasla() {
        System.out.println(model + " temizlik gorevine basladi. Hazne: " + hazneKapasitesi + "L");
    }

    // Arayuz metodunun ezilmesi (Override)
    @Override
    public void sarjEt() {
        bataryaSeviyesi = 100;
        System.out.println(model + " istasyona baglandi ve sarj edildi. Yeni batarya: %100");
    }

    // Alt sinifa ozgu ozel bir metot (downcasting testi icin)
    public void hazneBosalt() {
        System.out.println(model + " cop haznesi bosaltildi.");
    }
}

class GuvenlikBotu extends OtonomSistem {
    boolean lazerAktif;

    public GuvenlikBotu(String model, int bataryaSeviyesi, boolean lazerAktif) {
        super(model, bataryaSeviyesi);
        this.lazerAktif = lazerAktif;
    }

    @Override
    public void goreveBasla() {
        System.out.println(model + " devriye gorevine basladi. Lazer: " + (lazerAktif ? "ACIK" : "KAPALI"));
    }
}

public class JavaOOPAdvanced17 {
    public static void main(String[] args) {
        // 4. Polimorfizm (Cok Bicimlilik)
        // Ust sinif referansi ile alt sinif nesnelerini yonetme (Upcasting - Otomatik)
        OtonomSistem sistem1 = new TemizlikBotu("RoboClean-X", 40, 2);
        OtonomSistem sistem2 = new GuvenlikBotu("Sentry-Guard", 85, true);

        System.out.println("--- Polimorfizm Calismasi ---");
        // Farkli siniflardan nesneler ayni metot cagrisina farkli tepkiler verir:
        sistem1.durumGoster();
        sistem1.goreveBasla();

        sistem2.durumGoster();
        sistem2.goreveBasla();

        System.out.println("\n--- Arayuz (Interface) Calismasi ---");
        // TemizlikBotu ayni zamanda SarjEdilebilir'dir.
        if (sistem1 instanceof SarjEdilebilir) {
            SarjEdilebilir sarjEdilecekCihaz = (SarjEdilebilir) sistem1; // Upcasting / Casting
            sarjEdilecekCihaz.sarjEt();
        }

        System.out.println("\n--- Tip Donusumu (Type Casting / Downcasting) ---");
        // Ust sinif referansini, alt sinifin kendi turune donusturme (Downcasting - Manuel)
        // Hata almamak icin onceden 'instanceof' ile kontrol etmek guvenlidir.
        if (sistem1 instanceof TemizlikBotu) {
            TemizlikBotu temizlikci = (TemizlikBotu) sistem1; // Downcasting
            temizlikci.hazneBosalt(); // Alt sinifa ozgu metoda eristik!
        }
    }
}
