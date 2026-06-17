from typing import List

# Python'da liste ve boyutunu gondermek yerine, dogrudan listeyi gondermek yeterlidir (boyut len(liste) ile alinabilir).
def sistem_taramasi_yap(sensorler: List[int]):
    print("--- Sistem Taramasi Baslatildi ---")
    
    for i, sicaklik in enumerate(sensorler):
        if sicaklik >= 85:
            print(f"Sensor {i}: {sicaklik} derece -> KRIZ!")
        else:
            print(f"Sensor {i}: {sicaklik} derece -> Normal")

def main():
    fabrikaSensorleri = [40, 42, 88, 45, 91]
    
    # Listeyi fonksiyona parametre olarak gonderiyoruz
    sistem_taramasi_yap(fabrikaSensorleri)

if __name__ == "__main__":
    main()
