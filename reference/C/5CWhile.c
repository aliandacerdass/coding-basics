#include <stdio.h>

int main() {
    int basinc = 50;

    // Basınç 100'den küçük olduğu SÜRECE bu bloğu çalıştır
    while (basinc < 100) {
        printf("Normal operasyon. Guncel basinc: %d\n", basinc);
        
        // Basıncı her adımda 15 birim artırıyoruz ki sonsuz döngüye girmeyelim
        basinc = basinc + 15; 
    }

    printf("KRITIK: Basinc 100'e ulasti veya gecti! Sistem durduruldu.\n");
    return 0;
}