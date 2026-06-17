public class JavaArrayAndMethodEx11 {
    // Dizi alan metot.
    public static void sistemTaramasiYap(int[] sensorler) {
        System.out.println("--- Sistem Taramasi Baslatildi ---");
        
        for(int i = 0; i < sensorler.length; i++) {
            if (sensorler[i] >= 85) {
                System.out.println("Sensor " + i + ": " + sensorler[i] + " derece -> KRIZ!");
            } else {
                System.out.println("Sensor " + i + ": " + sensorler[i] + " derece -> Normal");
            }
        }
    }

    public static void main(String[] args) {
        // 5 elemanli bir dizi
        int[] fabrikaSensorleri = {40, 42, 88, 45, 91}; 

        // Diziyi metoda yolluyoruz.
        sistemTaramasiYap(fabrikaSensorleri); 
    }
}
