public class JavaArrays9 {
    public static void main(String[] args) {
        // 5 elemanli bir tam sayi (int) dizisi olusturuyoruz.
        int[] isiSensorleri = {35, 42, 38, 88, 40}; 

        // Sayma islemi 0'dan baslar.
        System.out.println("1. Sensorun degeri: " + isiSensorleri[0]); // Cikti: 35
        System.out.println("4. Sensorun degeri: " + isiSensorleri[3]); // Cikti: 88

        // Dizilerde donmek icin geleneksel for ve for-each dongusu kullanilabilir
        System.out.println("\n--- Geleneksel for ile tarama ---");
        for(int i = 0; i < isiSensorleri.length; i++) {
            System.out.println("Sensor " + i + ": " + isiSensorleri[i] + " derece");
        }

        System.out.println("\n--- For-Each ile tarama ---");
        for(int sicaklik : isiSensorleri) {
            System.out.println("Sensor sicakligi: " + sicaklik + " derece");
        }
    }
}
