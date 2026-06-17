public class JavaWhile5 {
    public static void main(String[] args) {
        int basinc = 50;

        // Basinc 100'den kucuk oldugu SURECE bu blogu calistir
        while (basinc < 100) {
            System.out.println("Normal operasyon. Guncel basinc: " + basinc);
            
            // Basinci her adimda 15 birim artiriyoruz ki sonsuz donguye girmeyelim
            basinc = basinc + 15; 
        }

        System.out.println("KRITIK: Basinc 100'e ulasti veya gecti! Sistem durduruldu.");
    }
}
