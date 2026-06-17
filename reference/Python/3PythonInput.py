def main():
    # Python'da kullanicidan veri almak icin input() kullanilir.
    # input() her zaman string (metin) dondurur, bu yuzden sayiya donusturmemiz gerekir (int() ile).
    
    # Kutuyu olusturup kullanicidan deger aliyoruz
    sicaklik_str = input("Makine sicaklik degerini girin: ")
    sicaklik = int(sicaklik_str) # Tip donusumu (Type casting)

    print(f"Kaydedilen sicaklik: {sicaklik} derece")

if __name__ == "__main__":
    main()
