#include <stdio.h>
#include <stdlib.h> // malloc ve free komutları için gerekli

int main() {
    int ajanSayisi;
    int *ajanDurumları; // Dizimizin başlangıç adresini tutacak pointer

    printf("Kac adet otonom ajan baslatilacak?: ");
    scanf("%d", &ajanSayisi);

    // MALLOC KULLANIMI
    // ajanSayisi kadar int (her biri 4 byte) yer ayırtıyoruz.
    // malloc bize bu alanın başlangıç adresini veriyor, biz de pointer'a atıyoruz.
    ajanDurumları = (int*) malloc(ajanSayisi * sizeof(int));

    if (ajanDurumları == NULL) {
        printf("Hata: RAM'de yeterli yer yok!\n");
        return 1; // Programı hatayla kapat
    }

    // Dinamik olarak oluşturduğumuz alanı normal bir dizi gibi kullanabiliriz
    for(int i = 0; i < ajanSayisi; i++) {
        ajanDurumları[i] = 1; // 1: Aktif, 0: Pasif
        printf("%d. Ajan basariyla aktif edildi.\n", i + 1);
    }

    // İŞİMİZ BİTTİ, HAFIZAYI İADE EDİYORUZ (Çok Kritik!)
    free(ajanDurumları);
    printf("Sistem kapatildi, hafiza isletim sistemine iade edildi.\n");

    return 0;
}