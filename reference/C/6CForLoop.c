#include <stdio.h>

int main() {
    printf("Uretim hattindaki robotlar baslatiliyor...\n");

    // i değişkeni 1'den başlar, 5'e kadar (5 dahil) birer birer artarak döner
    for (int i = 1; i <= 5; i++) {
        printf("%d numarali otonom ajan aktif edildi.\n", i);
    }

    printf("Tum ajanlar devrede.\n");
    return 0;
}