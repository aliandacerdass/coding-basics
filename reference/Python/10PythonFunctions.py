# Python'da fonksiyon tanimlamak icin 'def' anahtar kelimesi kullanilir.
# Python yukaridan asagiya calistigi icin, fonksiyonun cagrilmadan once tanimlanmasi gerekir.
def kriz_analizi(sicaklik: int) -> int:
    if sicaklik >= 85:
        print(f" -> KRITIK: Sicaklik {sicaklik}! Acil durum protokolu baslatiliyor.")
        return 1  # Kriz var
    else:
        print(f" -> BILGI: Sicaklik {sicaklik}. Normal operasyon.")
        return 0  # Kriz yok

def main():
    anlikDeger1 = 45
    anlikDeger2 = 90

    print("1. Kontrol:")
    durum1 = kriz_analizi(anlikDeger1)

    print("2. Kontrol:")
    durum2 = kriz_analizi(anlikDeger2)

if __name__ == "__main__":
    main()
