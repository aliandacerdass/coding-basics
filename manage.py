import os
import sys
import shutil
import subprocess

def print_help():
    print("--- SYNTAX PLAYGROUND / PRACTICE MANAGER ---")
    print("Kullanim:")
    print("  python manage.py reset           -> Tum pratik klasorunu temizler ve sablonlari kopyalar.")
    print("  python manage.py list            -> Pratik dosyalarini ve tamamlanma durumlarini listeler.")
    print("  python manage.py check <lang> <num> -> Belirli bir pratik dosyasini derler ve calistirir.")
    print("  python manage.py help            -> Bu yardim mesajini gosterir.")
    print("\nOrnekler:")
    print("  python manage.py check C 2")
    print("  python manage.py check Python 5")
    print("  python manage.py check Java 1")

def reset_practice():
    print("Pratik dosyalari sifirlaniyor...")
    for lang in ["C", "Python", "Java"]:
        dest_dir = os.path.join("practice", lang)
        src_dir = os.path.join("templates", lang)
        if os.path.exists(dest_dir):
            shutil.rmtree(dest_dir)
        os.makedirs(dest_dir, exist_ok=True)
        if os.path.exists(src_dir):
            for file in os.listdir(src_dir):
                shutil.copy(os.path.join(src_dir, file), os.path.join(dest_dir, file))
    print("Basarili! Sablonlar 'practice/' klasorune kopyalandi. Pratik yapmaya baslayabilirsiniz!")

def list_practice():
    print("--- PRATIK DOSYALARI LISTESI ---")
    langs = ["C", "Python", "Java"]
    
    for lang in langs:
        practice_dir = os.path.join("practice", lang)
        print(f"\n[{lang.upper()}]")
        if not os.path.exists(practice_dir) or not os.listdir(practice_dir):
            print("  (Pratik klasoru bos veya olusturulmamis. 'python manage.py reset' komutunu calistirin.)")
            continue
            
        # Helper key to sort by numeric value in file name
        def get_file_num(x):
            digits = ''.join(filter(str.isdigit, x))
            return int(digits) if digits else 999

        files = sorted(os.listdir(practice_dir), key=get_file_num)
        for f in files:
            if f.startswith(".") or not (f.endswith(".c") or f.endswith(".py") or f.endswith(".java")):
                continue
            path = os.path.join(practice_dir, f)
            # Check for TODOs
            with open(path, "r", encoding="utf-8", errors="ignore") as file_obj:
                content = file_obj.read()
            todo_count = content.upper().count("TODO")
            status = "🔴 Cozulmedi" if todo_count > 0 else "🟢 Tamamlandi!"
            print(f"  {f:<30} | Durum: {status} ({todo_count} TODO kaldi)")

def find_file(lang, num_str):
    practice_dir = os.path.join("practice", lang)
    if not os.path.exists(practice_dir):
        return None
    for f in os.listdir(practice_dir):
        # Extract numbers
        digits = ''.join(filter(str.isdigit, f))
        if digits == num_str:
            return os.path.join(practice_dir, f)
    return None

def check_practice(lang, num_str):
    lang_mapped = {"c": "C", "python": "Python", "java": "Java"}
    lang = lang_mapped.get(lang.lower(), lang)
    
    file_path = find_file(lang, num_str)
    if not file_path:
        print(f"Hata: {lang} dilinde {num_str} numarali pratik dosyasi bulunamadi!")
        return

    print(f"Calistiriliyor: {file_path} ...\n")
    
    if lang == "C":
        # Compile C
        out_name = "temp_c_run.out"
        compile_cmd = ["gcc", file_path, "-o", out_name]
        try:
            subprocess.run(compile_cmd, check=True)
            # Run C
            run_cmd = [f"./{out_name}"]
            subprocess.run(run_cmd)
            # Clean
            if os.path.exists(out_name):
                os.remove(out_name)
        except subprocess.CalledProcessError as e:
            print("\nDerleme Hatasi!")
        except Exception as e:
            print(f"\nHata olustu: {e}")
            
    elif lang == "Python":
        # Run Python
        try:
            subprocess.run(["python3", file_path])
        except Exception as e:
            print(f"\nHata olustu: {e}")
            
    elif lang == "Java":
        # Compile Java
        # Java needs to compile with javac, then run. Since Java source file names are e.g. JavaBasics1.java,
        # class name matches the file name (excluding extension)
        base_name = os.path.basename(file_path)
        class_name = os.path.splitext(base_name)[0]
        dir_name = os.path.dirname(file_path)
        
        try:
            subprocess.run(["javac", file_path], check=True)
            # Run Java class (need to run it from its directory or with -cp)
            subprocess.run(["java", "-cp", dir_name, class_name])
            # Clean up .class file
            class_file = os.path.join(dir_name, f"{class_name}.class")
            if os.path.exists(class_file):
                os.remove(class_file)
        except subprocess.CalledProcessError as e:
            print("\nDerleme Hatasi!")
        except Exception as e:
            print(f"\nHata olustu: {e}")

def main():
    if len(sys.argv) < 2:
        print_help()
        return

    action = sys.argv[1].lower()
    if action == "reset":
        reset_practice()
    elif action == "list":
        list_practice()
    elif action == "check":
        if len(sys.argv) < 4:
            print("Hata: check komutu icin dil ve numara belirtmelisiniz!")
            print("Ornek: python manage.py check C 2")
            return
        check_practice(sys.argv[2], sys.argv[3])
    elif action in ["help", "-h", "--help"]:
        print_help()
    else:
        print(f"Gecersiz komut: {action}")
        print_help()

if __name__ == "__main__":
    main()
