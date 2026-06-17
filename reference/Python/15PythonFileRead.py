def main():
    dosya_yolu = "rapor.txt"
    
    # 'r' modunda (read - okuma) dosyayi aciyoruz.
    try:
        with open(dosya_yolu, "r", encoding="utf-8") as dosya:
            print("--- RAPOR DOSYASI OKUNUYOR ---\n")
            
            # Satir satir okumak icin dongu kurabiliriz
            for satir in dosya:
                # print() kendisi varsayilan olarak satir sonu ekler, satirdaki \n ile birlesince 
                # cift satir atlamamasi icin end="" kullaniyoruz
                print(satir, end="")
                
        print("\n\n--- DOSYA OKUMA TAMAMLANDI ---")
    except FileNotFoundError:
        print("Hata: Dosya bulunamadi! (Once yazma kodunu calistirdiginizdan emin olun)")

if __name__ == "__main__":
    main()
