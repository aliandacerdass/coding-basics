def main():
    # Kullanicidan sicaklik degerini aliyoruz
    sicaklik = int(input("Makine sicakligini girin: "))

    # Python'da kosul ifadelerinde parantez () zorunlu degildir.
    # if, elif ve else bloklari ":" ile biter ve icerikler girintilenir (genellikle 4 bosluk).
    if sicaklik >= 85:
        print(f"KRITIK UYARI: Sicaklik {sicaklik} derece! Sistem durdurulmali.")
    elif 50 < sicaklik < 85: # Python'da zincirleme karsilastirma yapilabilir! (C/Java'da '&&' gerekir)
        # Python'da VE icin 'and', VEYA icin 'or', DEGIL icin 'not' kelimeleri kullanilir.
        print(f"BILGI: Sicaklik {sicaklik} derece. Normal operasyon sinirlarinda.")
    else:
        print("BILGI: Sicaklik cok dusuk. Isinma bekleniyor.")

if __name__ == "__main__":
    main()
