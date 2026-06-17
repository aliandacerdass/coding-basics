#include <stdio.h>

// Fonksiyonu 'main'den önce tanımlıyoruz ki bilgisayar onu tanısın.
// int döndürecek (0: Normal, 1: Kriz) ve içeri int tipinde bir değer (sicaklik) alacak.
int krizAnalizi(int sicaklik) {
    if (sicaklik >= 85) {
        printf(" -> KRITIK: Sicaklik %d! Acil durum protokolu baslatiliyor.\n", sicaklik);
        return 1; // Kriz var
    } else {
        printf(" -> BILGI: Sicaklik %d. Normal operasyon.\n", sicaklik);
        return 0; // Kriz yok
    }
}

int main() {
    int anlikDeger1 = 45;
    int anlikDeger2 = 90;

    // Fonksiyonu çağırıyoruz ve gönderdiğimiz değerin sonucunu alıyoruz.
    printf("1. Kontrol:\n");
    int durum1 = krizAnalizi(anlikDeger1);

    printf("2. Kontrol:\n");
    int durum2 = krizAnalizi(anlikDeger2);

    return 0;
}