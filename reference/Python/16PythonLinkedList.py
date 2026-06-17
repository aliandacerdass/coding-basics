class Dugum:
    # Dugum (Node) yapimizi tanimliyoruz
    def __init__(self, kriz_derecesi: int):
        self.kriz_derecesi = kriz_derecesi # Asil verimiz
        self.sonraki = None                 # Sonraki dugumu isaret edecek referans (Varsayilan None)

class BagliListe:
    def __init__(self):
        self.head = None

    def basa_ekle(self, yeni_kriz: int):
        # 1. Yeni dugumu olustur
        yeni_dugum = Dugum(yeni_kriz)
        # 2. Yeni dugumun sonrakisi mevcut basi gostersin
        yeni_dugum.sonraki = self.head
        # 3. Bas artik yeni dugumu gostersin
        self.head = yeni_dugum

    def listeyi_yazdir(self):
        gecici = self.head
        while gecici:
            print(f"Kriz Derecesi: {gecici.kriz_derecesi}")
            gecici = gecici.sonraki

def main():
    # 1. Bagli Liste olusturup verileri dolduruyoruz
    liste = BagliListe()
    
    # Manuel olusturma (C kodundaki gibi baglama)
    head = Dugum(10)
    ikinci = Dugum(50)
    ucuncu = Dugum(90)
    
    head.sonraki = ikinci
    ikinci.sonraki = ucuncu
    
    liste.head = head
    
    print("--- Manuel Bagli Liste ---")
    liste.listeyi_yazdir()
    
    # 2. Fonksiyon kullanarak listenin basina ekleme yapiyoruz
    liste.basa_ekle(5)
    print("\n--- Basa Ekleme Sonrasi Liste ---")
    liste.listeyi_yazdir()

if __name__ == "__main__":
    main()
