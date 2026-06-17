import sys
import gc

def main():
    # Python'da C'deki gibi manuel hafiza yonetimi (malloc/free) yoktur.
    # Otomatik Bellek Yonetimi (Automatic Memory Management) vardir.
    # Python referans sayma (Reference Counting) ve cop toplayici (Garbage Collector) kullanilir.
    
    print("--- Python Bellek Yonetimi ---")
    
    # Bir nesne olusturulup referans atandiginda referans sayisi artar
    liste1 = [1, 2, 3]
    ref_sayisi = sys.getrefcount(liste1) - 1 # getrefcount fonksiyonu da gecici referans olusturdugu icin 1 cikartiriz
    print(f"Liste1'in referans sayisi: {ref_sayisi}")

    liste2 = liste1 # liste1 ile ayni nesneyi isaret ediyorlar
    ref_sayisi = sys.getrefcount(liste1) - 1
    print(f"Referans atamasindan sonra referans sayisi: {ref_sayisi}")

    # Referanslar silindiginde veya None yapildiginda referans sayisi azalir
    # Referans sayisi 0'a ulasan nesne bellekten otomatik temizlenir.
    liste1 = None
    liste2 = None
    
    # Cop toplayiciyi manuel tetikleme ornegi (Normalde Python arka planda kendisi yapar)
    gc.collect()
    print("Cop toplayici manuel calistirildi. Sahipsiz bellek alanlari temizlendi.")

if __name__ == "__main__":
    main()
