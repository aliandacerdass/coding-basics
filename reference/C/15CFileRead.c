#include <stdio.h>
#include <stdlib.h> // exit(1) gibi acil çıkışlar için

int main() {
    FILE *dosyaYolGosterici;
    char satir[200]; // Okunan her bir satırı geçici olarak tutacağımız katar (vagonlar)

    // Dosyayı 'r' (read - okuma) modunda açıyoruz
    dosyaYolGosterici = fopen("rapor.txt", "r");

    if (dosyaYolGosterici == NULL) {
        printf("Hata: Dosya bulunamadi! (Once yazma kodunu calistirdigindan emin ol)\n");
        return 1;
    }

    printf("--- RAPOR DOSYASI OKUNUYOR ---\n\n");

    // fgets(nereyeKaydedeyim, kacKarakterMaksimum, hangiDosyadan)
    // fgets fonksiyonu NULL döndürene kadar (dosya bitene kadar) okumaya devam et
    while (fgets(satir, sizeof(satir), dosyaYolGosterici) != NULL) {
        // Okuduğumuz satırı ekrana basıyoruz
        printf("%s", satir); 
    }

    // Okuma bitti, dosyayı kapatıyoruz
    fclose(dosyaYolGosterici);
    printf("\n\n--- DOSYA OKUMA TAMAMLANDI ---\n");

    return 0;
}