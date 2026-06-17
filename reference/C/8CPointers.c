#include <stdio.h>

int main() {
    // 1. Normal bir değişken (Ev) oluşturuyoruz
    int makineHizi = 1500;    
    
    // 2. Bir Pointer (Postacı) oluşturuyoruz
    // Başına * koyarak bunun adres tutacağını söylüyoruz
    int *hizGosterici;        

    // 3. Pointer'a, makineHizi değişkeninin ADRESİNİ (&) veriyoruz
    hizGosterici = &makineHizi; 

    // YAZDIRMA KIYASLAMALARI
    printf("1. Degiskenin kendi degeri: %d\n", makineHizi);
    
    // %p (Pointer) formatı, hafıza adreslerini (0x...) yazdırmak için kullanılır
    printf("2. Degiskenin hafizadaki adresi: %p\n", &makineHizi);
    
    printf("3. Pointer'in icinde tuttugu adres: %p\n", hizGosterici);
    
    // Pointer'ın başına * koyarsak, "bu adrese git ve içindekini oku" demiş oluruz
    printf("4. Pointer'in gosterdigi adresteki deger: %d\n", *hizGosterici);

    // --- EN CAN ALICI NOKTA ---
    // Pointer üzerinden o adresteki veriyi uzaktan değiştiriyoruz!
    *hizGosterici = 2500; 
    
    printf("\nPointer uzerinden degisim yapildiktan sonra:\n");
    printf("Makinenin yeni hizi: %d\n", makineHizi); 
    // Dikkat et: makineHizi'ni hiç ellemedik ama değeri değişti!

    return 0;
}