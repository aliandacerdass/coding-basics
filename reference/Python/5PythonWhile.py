def main():
    basinc = 50

    # Basinc 100'den kucuk oldugu SURECE bu blogu calistir
    while basinc < 100:
        print(f"Normal operasyon. Guncel basinc: {basinc}")
        
        # Basinci her adimda 15 birim artiriyoruz ki sonsuz donguye girmeyelim
        basinc = basinc + 15

    print("KRITIK: Basinc 100'e ulasti veya gecti! Sistem durduruldu.")

if __name__ == "__main__":
    main()
