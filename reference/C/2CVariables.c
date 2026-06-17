#include <stdio.h>
#include <math.h>
#include <stdlib.h>

int main(){
    int number = 15;    // int (Integer): Sadece tam sayıları tutar. 4 byte
    unsigned int yas = 25;//sadece pozitif sayılar
    short int kucukSayi = 32000;//2 byte 
    long int buyukSayi = 2000000000;//4-8 byte
    long long int cokBuyukSayi = 9000000000000000000;//8 byte yer kaplar.
    float numberF = 9.99f;   // float: Ondalıklı sayıları tutar.sonuna f konularak derleyiciye bildirilir.
                             //4 byte
    double numberD = 9.999999;//Hafızada 8 byte yer kaplar.Virgülden sonra yaklaşık 15 basamak doğruluk sağlar.
    long double cokHassasPi = 3.141592653589793238;//10-12 veya 16 byte kullanır.
    char harf = 'A';//CHAR (Karakter): Hafızada sadece 1 byte yer kaplar.Mutlaka tek tırnak (' ') içinde yazılır.
    char Name[] = "Andac";// char dizisi gibi

    printf("--- TAM SAYILAR ---\n");
    printf("Short int degeri: %hd\n", kucukSayi);
    printf("Int degeri: %d\n", number);
    printf("Unsigned int (Isaretsiz) degeri: %u\n", yas);
    printf("Long int degeri: %ld\n", buyukSayi);
    printf("Long long int degeri: %lld\n", cokBuyukSayi);


    printf("\n--- ONDALIKLI SAYILAR ---\n");
    printf("Float degeri: %f\n", numberF);
    printf("Double degeri: %lf\n", numberD);
    printf("Long double degeri: %Lf\n", cokHassasPi);

    printf("\n--- DIGER TIPLER ---\n");
    printf("Char (Karakter) degeri: %c\n", harf);
    printf("Isim: %s\n", Name);
    

    printf("Hello World");
    return 0 ;
}