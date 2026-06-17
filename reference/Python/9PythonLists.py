def main():
    # Python'da C/Java'daki sabit boyutlu diziler yerine dinamik buyuyebilen 'list' yapisi kullanilir.
    isiSensorleri = [35, 42, 38, 88, 40]

    # Sayma islemi 0'dan baslar.
    print(f"1. Sensorun degeri: {isiSensorleri[0]}") # Cikti: 35
    print(f"4. Sensorun degeri: {isiSensorleri[3]}") # Cikti: 88

    # Listelerde donmek icin dogrudan elemanlar uzerinde donulebilir (for-each benzeri)
    # veya index kullanmak icin range(len(...)) kullanilabilir.
    print("\n--- Tum Sistem Taramasi (Elemanlar uzerinden) ---")
    for sensor in isiSensorleri:
        print(f"Sensor degeri: {sensor} derece")

    print("\n--- Tum Sistem Taramasi (Indeksler uzerinden) ---")
    for i in range(len(isiSensorleri)):
        print(f"Sensor {i}: {isiSensorleri[i]} derece")

if __name__ == "__main__":
    main()
