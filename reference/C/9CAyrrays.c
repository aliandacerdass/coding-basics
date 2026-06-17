#include <stdio.h>

int main() {
    // 5 elemanlı bir tam sayı (int) dizisi oluşturuyoruz.
    int isiSensorleri[5] = {35, 42, 38, 88, 40}; 

    // DİKKAT: C'de (ve Python, Java'da) sayma işlemi 1'den değil, 0'dan başlar!
    // İlk vagon 0. indekstir.
    
    printf("1. Sensorun degeri: %d\n", isiSensorleri[0]); // Çıktı: 35
    printf("4. Sensorun degeri: %d\n", isiSensorleri[3]); // Çıktı: 88

    // Dizilerde dönmek için en iyi yöntem 'for' döngüsüdür
    printf("\n--- Tum Sistem Taramasi ---\n");
    for(int i = 0; i < 5; i++) {
        printf("Sensor %d: %d derece\n", i, isiSensorleri[i]);
    }

    return 0;
}