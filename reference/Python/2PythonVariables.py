def main():
    # Python dinamik tiplidir (Dynamic Typing). Veri tipini belirtmeye gerek yoktur.
    # Hafiza yonetimini Python kendisi yapar.
    
    number = 15          # int: Sinirsiz buyuklukte tam sayi tutabilir!
    yas = 25             # Pozitif/negatif ayrimi yoktur, hepsi int'tir.
    kucukSayi = 32000    # C'deki short int yerine yine int kullanilir.
    buyukSayi = 2000000000
    cokBuyukSayi = 9000000000000000000
    
    numberF = 9.99       # float: Python'da tum ondalikli sayilar float'tir (C'deki double hassasiyetindedir).
    numberD = 9.999999
    cokHassasPi = 3.141592653589793238
    
    harf = 'A'           # str: Python'da karakter tipi yoktur, tek karakterlik metinler de str'dir.
    Name = "Andac"       # str: Cift veya tek tirnak kullanilabilir.
    
    print("--- TAM SAYILAR ---")
    print(f"Short int degeri: {kucukSayi}")
    print(f"Int degeri: {number}")
    print(f"Yas degeri: {yas}")
    print(f"Long int degeri: {buyukSayi}")
    print(f"Long long int degeri: {cokBuyukSayi}")

    print("\n--- ONDALIKLI SAYILAR ---")
    print(f"Float degeri: {numberF}")
    print(f"Double degeri: {numberD}")
    print(f"Cok hassas Pi degeri: {cokHassasPi}")

    print("\n--- DIGER TIPLER ---")
    print(f"Char (String) degeri: {harf}")
    print(f"Isim: {Name}")
    
    print("Hello World")

if __name__ == "__main__":
    main()
