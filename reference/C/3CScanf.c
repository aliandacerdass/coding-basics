#include <stdio.h>

int main() {
    int sicaklik; // Kutuyu oluşturduk ama içi boş

    printf("Makine sicaklik degerini girin: ");
    
    // Kullanıcıdan tam sayı (%d) alıp, 'sicaklik' değişkeninin ADRESİNE (&) yazıyoruz
    scanf("%d", &sicaklik); 

    printf("Kaydedilen sicaklik: %d derece\n", sicaklik);

    return 0;
}