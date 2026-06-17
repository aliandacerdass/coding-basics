# C'deki Struct yapisinin yerine Python'da Nesne Yonelimli Programlama (OOP) ve Siniflar (Class) kullanilir.
class OtonomAjan:
    # Yapici metot (__init__) nesne olusturuldugunda otomatik calisir (Constructor)
    # self kelimesi nesnenin kendisine isaret eder (C++ ve Java'daki 'this' gibi)
    def __init__(self, id_no: int, isim: str, anlik_sicaklik: float):
        self.id = id_no
        self.isim = isim
        self.anlik_sicaklik = anlik_sicaklik

    def bilgileri_goster(self):
        print(f"Ajan ID: {self.id} | Isim: {self.isim} | Sicaklik: {self.anlik_sicaklik:.1f}")

def main():
    # Siniftan nesneler uretiyoruz
    ajan1 = OtonomAjan(101, "Alfa-Gozcu", 45.5)
    ajan2 = OtonomAjan(102, "Beta-Analiz", 60.2)

    # Nesnelerin ozelliklerine ve metotlarina erisiyoruz
    ajan1.bilgileri_goster()
    ajan2.bilgileri_goster()

if __name__ == "__main__":
    main()
