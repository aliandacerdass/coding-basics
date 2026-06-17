#include <stdio.h>

int main() {
    int sicaklik;

    printf("Makine sicakligini girin: ");
    scanf("%d", &sicaklik);

    // Koşullar parantez () içine, yapılacak işlemler süslü parantez {} içine yazılır.
    if (sicaklik >= 85) {
        printf("KRITIK UYARI: Sicaklik %d derece! Sistem durdurulmali.\n", sicaklik);
    } 
    else if (sicaklik > 50 && sicaklik < 85) { // && işareti 'VE' demektir
        printf("BILGI: Sicaklik %d derece. Normal operasyon sinirlarinda.\n", sicaklik);
    } 
    else {
        printf("BILGI: Sicaklik cok dusuk. Isinma bekleniyor.\n");
    }

    return 0;
}