def main():
    for i in range(1, 6):
        if i == 3:
            print(f"Ajan {i} bakimda, bu adim atlandi (continue).")
            continue  # Alt satira inmez, direkt sonraki tura (i=4) gecer
        
        if i == 5:
            print("Kritik ariza algilandi! Sistem acil durduruluyor (break).")
            break  # Donguyu tamamen sonlandirir

        print(f"Ajan {i} normal calisiyor.")

if __name__ == "__main__":
    main()
