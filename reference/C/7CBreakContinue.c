#include <stdio.h>

int main() {
    for (int i = 1; i <= 5; i++) {
        
        if (i == 3) {
            printf("Ajan %d bakimda, bu adim atlandi (continue).\n", i);
            continue; // Alt satıra inmez, direkt 4. tura (i=4) geçer
        }
        
        if (i == 5) {
            printf("Kritik ariza algilandi! Sistem acil durduruluyor (break).\n");
            break; // Döngüyü tamamen sonlandırır, 5 numaralı ajanı başlatmaz
        }
        
        printf("Ajan %d normal calisiyor.\n", i);
    }

    return 0;
}