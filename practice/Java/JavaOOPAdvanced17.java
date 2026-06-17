// TODO: 'SarjEdilebilir' adinda bir arayuz (interface) tanimlayin. 
// Icinde govdesiz 'void sarjEt();' metodu olsun.

// TODO: 'OtonomSistem' adinda bir soyut sinif (abstract class) tanimlayin.
// Degiskenler: model (String), bataryaSeviyesi (int)
// Bir yapici metot (constructor) ekleyin.
// 'public abstract void goreveBasla();' soyut metodunu ve normal 'public void durumGoster()' metodunu ekleyin.

// TODO: 'TemizlikBotu' sinifini 'OtonomSistem'den kalitin (extends) ve 'SarjEdilebilir'i uygulayin (implements).
// Ek degisken: hazneKapasitesi (int). Yapici metodunu super() kullanarak yazin.
// goreveBasla() ve sarjEt() metotlarini @Override edin. 
// Kendine ozgu 'public void hazneBosalt()' metodu ekleyin.

// TODO: 'GuvenlikBotu' sinifini 'OtonomSistem'den kalitin (extends).
// Ek degisken: lazerAktif (boolean). Yapici metodunu super() kullanarak yazin.
// goreveBasla() metodunu @Override edin.

public class JavaOOPAdvanced17 {
    public static void main(String[] args) {
        // TODO: Polimorfizm (Upcasting) kullanarak OtonomSistem tipinde iki nesne olusturun.
        // Biri TemizlikBotu ("RoboClean-X", 40, 2) digeri GuvenlikBotu ("Sentry-Guard", 85, true) referansini tutsun.

        // TODO: Her iki nesne icin durumGoster() ve goreveBasla() metotlarini cagirin.

        // TODO: sistem1 nesnesinin SarjEdilebilir arayuzunu uygulayip uygulamadigini 'instanceof' ile kontrol edin.
        // Eger uyguluyorsa, nesneyi SarjEdilebilir tipine cast edin (donusturun) ve sarjEt() metodunu cagirin.

        // TODO: sistem1 nesnesinin TemizlikBotu tipinde olup olmadigini 'instanceof' ile kontrol edin.
        // Eger oyleyse, nesneyi TemizlikBotu tipine downcast edin ve hazneBosalt() metodunu cagirin.
    }
}
