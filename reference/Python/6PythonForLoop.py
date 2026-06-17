def main():
    print("Uretim hattindaki robotlar baslatiliyor...")

    # Python'da for dongusu genellikle koleksiyonlar veya range() uzerinde gezinmek icin kullanilir.
    # range(start, stop_exclusive) seklinde calisir. range(1, 6) -> 1, 2, 3, 4, 5
    for i in range(1, 6):
        print(f"{i} numarali otonom ajan aktif edildi.")

    print("Tum ajanlar devrede.")

if __name__ == "__main__":
    main()
