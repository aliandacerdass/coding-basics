def main():
    # Python'da dosya acmak icin 'with open()' yapisi onerilir.
    # Bu yapi, islem bittiginde veya bir hata olustugunda dosyayi OTOMATIK olarak kapatir.
    # 'w' modunda (write - yazma) aciyoruz. Dosya yoksa olusturulur, varsa ustune yazilir.
    
    dosya_yolu = "rapor.txt"
    
    try:
        with open(dosya_yolu, "w", encoding="utf-8") as dosya:
            dosya.write("--- GÜNLÜK SISTEM RAPORU ---\n")
            dosya.write("Tarih: 01 Mayis 2026\n")
            dosya.write("Durum: Tum sistemler normal operasyon sinirlarinda.\n")
            dosya.write(f"Ajan Sayisi: {5}\n")
            
        print("Veriler rapor.txt dosyasina basariyla kaydedildi.")
    except IOError as e:
        print(f"Hata: Dosya yazma islemi basarisiz oldu! {e}")

if __name__ == "__main__":
    main()
