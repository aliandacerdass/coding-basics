# 🏋️‍♂️ Coding Basics (Temel Kodlama Pratikleri)

Bu depo; **C**, **Python** ve **Java** dillerinin temel programlama sözdizimini (syntax) yan yana kıyaslayarak pratik yapmanız ve istediğiniz zaman tekrar etmeniz amacıyla tasarlanmıştır.

Proje, kod yazma pratiğini baştan sona yönetebilmeniz için **interaktif bir yönetim aracıyla (`manage.py`)** donatılmıştır.

---

## 📁 Klasör Yapısı

Depo aşağıdaki gibi yapılandırılmıştır:

*   **`reference/`**: Dillerdeki konuların eksiksiz çözülmüş ve detaylı Türkçe yorum satırlarıyla açıklanmış kaynak kodları.
*   **`templates/`**: Boş kod blokları, çözülmesi gereken yönergeler ve `TODO` etiketleri içeren şablonlar.
*   **`practice/`**: Sizin kod yazacağınız aktif çalışma alanınız. Şablonlar buraya kopyalanır ve kodlarınızı burada yazıp test edersiniz.
*   **`manage.py`**: Sıfırlama, durum sorgulama ve test çalıştırma komutlarını barındıran interaktif Python yöneticisi.

---

## 🤖 `manage.py` Kullanım Rehberi

Çalışma ortamınızı yönetmek için kök dizinde bulunan `manage.py` dosyasını terminalden çalıştırabilirsiniz:

### 1. Çalışma Alanını Sıfırlama / Başlatma
Pratik yapmaya başlamak veya tüm ilerlemenizi sıfırlayıp temiz şablonlarla yeniden başlamak için:
```bash
python manage.py reset
```
*Bu komut `practice/` klasöründeki her şeyi temizler ve `templates/` altındaki boş şablonları oraya kopyalar.*

### 2. İlerleme Durumunu Listeleme
Hangi konuları tamamladığınızı ve çözülmemiş kaç `TODO` kaldığını kontrol etmek için:
```bash
python manage.py list
```
*Kodunuzdaki `TODO` etiketlerini temizledikçe durum yeşil (`Tamamlandı!`) olarak güncellenecektir.*

### 3. Kodu Derleme ve Çalıştırma
Yazdığınız pratik kodunun derlenip çalışıp çalışmadığını doğrudan test etmek için:
```bash
python manage.py check <Dil> <KonuNumarası>
```
*   **C** kodları otomatik olarak `gcc` ile derlenir, çalıştırılır ve ardından geçici derleme dosyaları temizlenir.
*   **Python** kodları yorumlayıcı ile doğrudan çalıştırılır.
*   **Java** kodları `javac` ile derlenip `java` ile çalıştırılır, ardından sınıf dosyaları temizlenir.

**Örnekler:**
```bash
python manage.py check C 2            # C'deki Variables konusunu çalıştırır
python manage.py check Python 5       # Python'daki While konusunu çalıştırır
python manage.py check Java 12        # Java'daki Classes konusunu çalıştırır
```

---

## 📚 Kapsanan Konular

Dillerde işlenen konular sırasıyla şunlardır (Java için ileri düzey OOP konularını içeren ek bir bölüm bulunmaktadır):

| No | Konu Başlığı | C Dosyası | Python Dosyası | Java Sınıfı |
|:--:|---|---|---|---|
| **1** | Temel Çıktı & Yapı | `1CBasics.c` | `1PythonBasics.py` | `JavaBasics1.java` |
| **2** | Değişkenler & Veri Tipleri | `2CVariables.c` | `2PythonVariables.py` | `JavaVariables2.java` |
| **3** | Konsol Girdisi (Input) | `3CScanf.c` | `3PythonInput.py` | `JavaScanner3.java` |
| **4** | Karar Yapıları (If-Else) | `4CIf-Else.c` | `4PythonIfElse.py` | `JavaIfElse4.java` |
| **5** | While Döngüsü | `5CWhile.c` | `5PythonWhile.py` | `JavaWhile5.java` |
| **6** | For Döngüsü | `6CForLoop.c` | `6PythonForLoop.py` | `JavaForLoop6.java` |
| **7** | Break & Continue | `7CBreakContinue.c` | `7PythonBreakContinue.py` | `JavaBreakContinue7.java` |
| **8** | Referanslar & Değer Tipleri | `8CPointers.c` | `8PythonReferences.py` | `JavaReferences8.java` |
| **9** | Diziler / Listeler | `9CAyrrays.c` | `9PythonLists.py` | `JavaArrays9.java` |
| **10**| Fonksiyonlar / Metotlar | `10CFonctions.c` | `10PythonFunctions.py` | `JavaMethods10.java` |
| **11**| Dizi & Metot Alıştırması | `11CArrayAndFonEx.c` | `11PythonListAndFuncEx.py` | `JavaArrayAndMethodEx11.java` |
| **12**| Sınıflar & Nesneler (OOP) | `12CStruct.c` | `12PythonClasses.py` | `JavaClasses12.java` |
| **13**| Bellek Yönetimi | `13CDynamicMemoryManagement.c` | `13PythonMemoryManagement.py` | `JavaMemoryManagement13.java` |
| **14**| Dosyaya Yazma (File Write) | `14CFileWrite.c` | `14PythonFileWrite.py` | `JavaFileWrite14.java` |
| **15**| Dosyadan Okuma (File Read) | `15CFileRead.c` | `15PythonFileRead.py` | `JavaFileRead15.java` |
| **16**| Bağlı Liste (Linked List) | `16CLinkedList.c` | `16PythonLinkedList.py` | `JavaLinkedList16.java` |
| **17**| İleri Düzey OOP (Abstract, Interface, Casting, Polimorfizm) | - | - | `JavaOOPAdvanced17.java` |

İyi çalışmalar ve keyifli kodlamalar! 🚀

