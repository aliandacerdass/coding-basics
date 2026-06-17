#include <stdio.h>

int main() {
    // 1. FILE tipinde bir pointer oluşturuyoruz (Dosyanın adresini tutacak)
    FILE *dosyaYolGosterici;

    // 2. Dosyayı 'w' (write - yazma) modunda açıyoruz
    // fopen(dosya_adi, mod) şeklinde kullanılır
    dosyaYolGosterici = fopen("rapor.txt", "w");

    // Güvenlik kontrolü: Dosya açılamadıysa (izin sorunu vs.) program çökmesin
    if (dosyaYolGosterici == NULL) {
        printf("Hata: Dosya olusturulamadi!\n");
        return 1;
    }

    // 3. Dosyaya veri yazmak (fprintf kullanılır, printf'in dosyaya yazan versiyonudur)
    fprintf(dosyaYolGosterici, "--- GÜNLÜK SISTEM RAPORU ---\n");
    fprintf(dosyaYolGosterici, "Tarih: 01 Mayis 2026\n");
    fprintf(dosyaYolGosterici, "Durum: Tum sistemler normal operasyon sinirlarinda.\n");
    fprintf(dosyaYolGosterici, "Ajan Sayisi: %d\n", 5); // Format belirleyicileri aynı çalışır

    // 4. İŞİMİZ BİTİNCE DOSYAYI KAPATMAK ZORUNDAYIZ
    fclose(dosyaYolGosterici);
    
    printf("Veriler rapor.txt dosyasina basariyla kaydedildi.\n");

    return 0;
}