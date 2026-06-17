public class JavaBreakContinue7 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            
            if (i == 3) {
                System.out.println("Ajan " + i + " bakimda, bu adim atlandi (continue).");
                continue; // Alt satira inmez, direkt 4. tura (i=4) gecer
            }
            
            if (i == 5) {
                System.out.println("Kritik ariza algilandi! Sistem acil durduruluyor (break).");
                break; // Donguyu tamamen sonlandirir, 5 numarali ajani baslatmaz
            }
            
            System.out.println("Ajan " + i + " normal calisiyor.");
        }
    }
}
