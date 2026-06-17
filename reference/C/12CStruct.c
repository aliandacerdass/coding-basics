#include <stdio.h>
#include <string.h> // Metin kopyalama işlemleri için gerekli

// 'OtonomAjan' adında kendi özel veri tipimizi (şablonumuzu) oluşturuyoruz
struct OtonomAjan {
    int id;
    char isim[20];
    float anlikSicaklik;
};

int main() {
    // Kendi yarattığımız tipten bir değişken (bir ajan) üretiyoruz
    struct OtonomAjan ajan1;

    // Nokta (.) operatörü ile ajanın içindeki özelliklere ulaşıp değer atıyoruz
    ajan1.id = 101;
    strcpy(ajan1.isim, "Alfa-Gozcu"); // C'de dizilere sonradan metin atamak için strcpy kullanılır
    ajan1.anlikSicaklik = 45.5;

    // Aynı şablondan ikinci bir ajan üretiyoruz ve tek satırda dolduruyoruz
    struct OtonomAjan ajan2 = {102, "Beta-Analiz", 60.2};

    // Verileri okuyalım
    printf("Ajan ID: %d | Isim: %s | Sicaklik: %.1f\n", ajan1.id, ajan1.isim, ajan1.anlikSicaklik);
    printf("Ajan ID: %d | Isim: %s | Sicaklik: %.1f\n", ajan2.id, ajan2.isim, ajan2.anlikSicaklik);

    return 0;
}