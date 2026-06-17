public class JavaMemoryManagement13 {
    public static void main(String[] args) {
        // Java'da bellek yonetimi otomatik olarak JVM (Java Virtual Machine) tarafindan yapilir.
        // Temel iki alan vardir: Stack (Yigin) ve Heap (Obek).
        
        // 1. Primitive veri tipleri ve referans degiskenlerinin kendisi STACK'te tutulur.
        int yas = 25; 
        
        // 2. Nesnelerin (Object) kendisi ise HEAP bellek alaninda tutulur.
        // 'new' ile olusturulan her nesne Heap'tedir.
        String isim = new String("Andac"); // Referans (isim) -> Stack'te, Asil veri ("Andac") -> Heap'te.

        System.out.println("Stack ve Heap kullanimi ornegi baslatildi.");
        System.out.println("Yas: " + yas + ", Isim: " + isim);

        // 3. Garbage Collector (Cop Toplayici): 
        // Heap'te bulunan ama artik hicbir referans tarafindan gosterilmeyen (sahipsiz) nesneleri tespit edip siler.
        isim = null; // "Andac" nesnesi Heap'te sahipsiz kaldi.
        
        // Garbage Collector'ı manuel olarak cagirmaya tesvik edebiliriz (kesin calisacagi garanti degildir, JVM karar verir).
        System.gc(); 
        System.out.println("Cöp toplayici (Garbage Collector) tetiklendi.");
    }
}
