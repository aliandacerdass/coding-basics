#include <stdio.h>
#include <stdlib.h> // malloc ve free için



// Düğüm (Node) yapımızı tanımlıyoruz
struct Dugum {
    int krizDerecesi;           // Asıl verimiz
    struct Dugum* sonraki;      // Bir sonraki düğümün hafıza adresini tutacak Pointer
};
// Listenin en başına yeni veri ekleyen fonksiyon
// Çift yıldız (**), "Bana bir Düğüm Pointer'ının adresini ver" demektir.
void basaEkle(struct Dugum** headReferansi, int yeniKriz) {
    
    // 1. Yeni düğüm için hafızada yer aç
    struct Dugum* yeniDugum = (struct Dugum*)malloc(sizeof(struct Dugum));
    
    // 2. Yeni düğüme veriyi yerleştir
    yeniDugum->krizDerecesi = yeniKriz;
    
    // 3. Yeni düğümün "sonraki" oku, şu anki mevcut baş düğümü (head) göstersin
    // (*headReferansi yazarak asıl head pointer'ının içindeki adrese ulaşıyoruz)
    yeniDugum->sonraki = *headReferansi; 
    
    // 4. Listenin asıl başını (head) artık bu yeni düğüm yap
    *headReferansi = yeniDugum; 
}

int main() {
    // 1. Üç adet pointer oluşturuyoruz (Henüz ortada ev yok, sadece adres tutucular var)
    struct Dugum* head = NULL;
    struct Dugum* ikinci = NULL;
    struct Dugum* ucuncu = NULL;

    // 2. RAM'den (Heap) her biri için dinamik yer ayırıyoruz (malloc)
    head = (struct Dugum*)malloc(sizeof(struct Dugum));
    ikinci = (struct Dugum*)malloc(sizeof(struct Dugum));
    ucuncu = (struct Dugum*)malloc(sizeof(struct Dugum));

    // 3. Verileri dolduruyor ve halatları (pointer) birbirine bağlıyoruz
    
    head->krizDerecesi = 10;          // C'de struct pointer'larının içine '.' yerine '->' ile girilir!
    head->sonraki = ikinci;           // İlk düğüm, ikinci düğümü işaret ediyor

    ikinci->krizDerecesi = 50;
    ikinci->sonraki = ucuncu;         // İkinci düğüm, üçüncü düğümü işaret ediyor

    ucuncu->krizDerecesi = 90;
    ucuncu->sonraki = NULL;           // Üçüncü düğüm sonuncu, bu yüzden NULL (Bitiş) işaret ediyor

    return 0;
}

