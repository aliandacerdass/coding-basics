def deger_degistir(sayi):
    # Python'da sayilar (int, float), metinler (str) ve demetler (tuple) IMMUTABLE (degistirilemez) tiplerdir.
    # Bu yuzden fonksiyona parametre olarak gecildiginde, asil deger degismez (kopyalanmis gibi davranir).
    sayi = 2500
    print(f"Fonksiyon icindeki deger: {sayi}")

def liste_degistir(liste):
    # Python'da listeler (list), sozlukler (dict) ve kumeler (set) MUTABLE (degistirilebilir) tiplerdir.
    # Referansla iletildikleri icin fonksiyon icindeki degisim disariyi da etkiler!
    liste[0] = 999
    print(f"Fonksiyon icindeki liste: {liste}")

def main():
    # 1. Degistirilemez (Immutable) Degisken Tipi
    makineHizi = 1500
    print(f"1. Baslangic degeri: {makineHizi}")
    deger_degistir(makineHizi)
    print(f"2. Fonksiyon sonrasi deger: {makineHizi} (Degismedi!)")

    # 2. Degistirilebilir (Mutable) Degisken Tipi
    isiSensorleri = [35, 42, 38]
    print(f"\n3. Liste baslangic degeri: {isiSensorleri}")
    liste_degistir(isiSensorleri)
    print(f"4. Fonksiyon sonrasi liste degeri: {isiSensorleri} (Degisti!)")

    # Python'da dogrudan C'deki gibi hafiza adresine isaret eden ve serbestce
    # aritmetik islemler yapilabilen pointer'lar yoktur. Guvenlik icin referans yapisi kullanilir.

if __name__ == "__main__":
    main()
