#include <stdio.h>

// Dizi alan fonksiyon. 'sensorler[]' bir dizi olduğunu, 'boyut' kaç elemanlı olduğunu belirtir.
void sistemTaramasiYap(int sensorler[], int boyut) {
    printf("--- Sistem Taramasi Baslatildi ---\n");
    
    for(int i = 0; i < boyut; i++) {
        if (sensorler[i] >= 85) {
            printf("Sensor %d: %d derece -> KRIZ!\n", i, sensorler[i]);
        } else {
            printf("Sensor %d: %d derece -> Normal\n", i, sensorler[i]);
        }
    }
}

int main() {
    // 5 elemanlı bir dizi
    int fabrikaSensorleri[5] = {40, 42, 88, 45, 91}; 

    // Diziyi fonksiyona yolluyoruz. Sadece adını yazmamız yeterli.
    // 5 sayısını da boyut olarak gönderiyoruz.
    sistemTaramasiYap(fabrikaSensorleri, 5); 

    return 0;
}