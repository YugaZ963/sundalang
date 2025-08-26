# Tutorial SundaLang - Bahasa Pemrograman Sunda

## Pendahuluan

SundaLang adalah bahasa pemrograman berorientasi objek yang menggunakan kata kunci berbahasa Sunda. Bahasa ini dirancang untuk memberikan pengalaman pemrograman yang natural bagi penutur bahasa Sunda sambil tetap mempertahankan kekuatan dan fleksibilitas Java.

## Instalasi

### Prasyarat
- Python 3.7+
- Java Development Kit (JDK) 8+

### Langkah Instalasi

1. Clone atau download repository SundaLang
2. Jalankan setup:
   ```bash
   python setup.py
   ```
3. Verifikasi instalasi:
   ```bash
   python test_transpiler.py
   ```

## Kata Kunci Dasar

### Struktur Program

| SundaLang | Java | Arti |
|-----------|------|------|
| `paket` | `package` | Paket/namespace |
| `asupkeun` | `import` | Import library |
| `kelas` | `class` | Kelas |
| `antarmuka` | `interface` | Interface |

### Access Modifiers

| SundaLang | Java | Arti |
|-----------|------|------|
| `umum` | `public` | Publik (dapat diakses semua) |
| `pribadi` | `private` | Privat (hanya dalam kelas) |
| `dilindungi` | `protected` | Protected |
| `statis` | `static` | Statis |
| `konstanta` | `final` | Final/konstanta |

### Tipe Data

| SundaLang | Java | Arti |
|-----------|------|------|
| `bilangan` | `int` | Bilangan bulat |
| `bilangan_panjang` | `long` | Bilangan bulat panjang |
| `pecah` | `float` | Bilangan pecahan |
| `pecah_gede` | `double` | Bilangan pecahan presisi ganda |
| `huruf` | `char` | Karakter |
| `teks` | `String` | Teks/string |
| `bener_salah` | `boolean` | Boolean (benar/salah) |
| `daptar<T>` | `List<T>` | Daftar/list |
| `peta<K,V>` | `Map<K,V>` | Peta/map |

### Kontrol Alur

| SundaLang | Java | Arti |
|-----------|------|------|
| `mun` | `if` | Jika |
| `sanes` | `else` | Selain/else |
| `pikeun` | `for` | Untuk/for loop |
| `samentawis` | `while` | Selama/while loop |
| `laksanakeun` | `do` | Lakukan/do |
| `sakumaha` | `switch` | Switch |
| `kasus` | `case` | Case |
| `standar` | `default` | Default |
| `eureun` | `break` | Berhenti/break |
| `teruskeun` | `continue` | Lanjutkan/continue |

### Kata Kunci Lainnya

| SundaLang | Java | Arti |
|-----------|------|------|
| `anyar` | `new` | Baru/new |
| `ieu` | `this` | Ini/this |
| `indung` | `super` | Induk/super |
| `mikeun` | `return` | Kembalikan/return |
| `bener` | `true` | Benar/true |
| `palsu` | `false` | Salah/false |
| `null` | `null` | Null |

### Exception Handling

| SundaLang | Java | Arti |
|-----------|------|------|
| `coba` | `try` | Coba/try |
| `tangkep` | `catch` | Tangkap/catch |
| `ahirna` | `finally` | Akhirnya/finally |
| `lempar` | `throw` | Lempar/throw |

## Contoh Program

### 1. Hello World

```sunda
// File: Hello.sunda
paket contoh.hello;

umum kelas Hello {
    umum statis void main(teks[] args) {
        System.out.println("Wilujeng Sumping ka SundaLang!");
        System.out.println("Kumaha damang?");
    }
}
```

**Cara menjalankan:**
```bash
# Transpile ke Java
python src/sundalang_transpiler.py examples/Hello.sunda

# Buat struktur direktori
mkdir -p output/contoh/hello
move output/Hello.java output/contoh/hello/

# Compile dan jalankan
cd output
javac contoh/hello/Hello.java
java -cp . contoh.hello.Hello
```

### 2. Variabel dan Tipe Data

```sunda
umum kelas ContohVariabel {
    umum statis void main(teks[] args) {
        // Tipe data dasar
        bilangan umur = 25;
        teks ngaran = "Asep Surasep";
        pecah tinggi = 170.5;
        bener_salah nikah = palsu;
        
        // Tampilkan nilai
        System.out.println("Ngaran: " + ngaran);
        System.out.println("Umur: " + umur + " taun");
        System.out.println("Tinggi: " + tinggi + " cm");
        System.out.println("Status nikah: " + nikah);
    }
}
```

### 3. Kontrol Alur

```sunda
umum kelas ContohKontrolAlur {
    umum statis void main(teks[] args) {
        bilangan nilai = 85;
        
        // If-else
        mun (nilai >= 90) {
            System.out.println("Nilai A - Alus pisan!");
        } sanes mun (nilai >= 80) {
            System.out.println("Nilai B - Alus!");
        } sanes mun (nilai >= 70) {
            System.out.println("Nilai C - Cukup");
        } sanes {
            System.out.println("Nilai D - Kudu diajar deui");
        }
        
        // For loop
        System.out.println("\nHitung ti 1 nepi ka 5:");
        pikeun (bilangan i = 1; i <= 5; i++) {
            System.out.println("Angka: " + i);
        }
        
        // While loop
        System.out.println("\nHitung mundur:");
        bilangan j = 5;
        samentawis (j > 0) {
            System.out.println(j);
            j--;
        }
        System.out.println("Réngsé!");
    }
}
```

### 4. Kelas dan Objek

```sunda
// File: Jalmi.sunda
paket contoh.oop;

umum kelas Jalmi {
    // Field pribadi
    pribadi teks ngaran;
    pribadi bilangan umur;
    pribadi teks alamat;
    
    // Konstruktor
    umum Jalmi(teks ngaran, bilangan umur) {
        ieu.ngaran = ngaran;
        ieu.umur = umur;
        ieu.alamat = "Teu dipikanyaho";
    }
    
    // Getter methods
    umum teks getNgaran() {
        mikeun ieu.ngaran;
    }
    
    umum bilangan getUmur() {
        mikeun ieu.umur;
    }
    
    // Setter methods
    umum void setNgaran(teks ngaran) {
        ieu.ngaran = ngaran;
    }
    
    umum void setUmur(bilangan umur) {
        mun (umur >= 0) {
            ieu.umur = umur;
        } sanes {
            System.out.println("Umur teu tiasa negatif!");
        }
    }
    
    // Method salam
    umum teks salam() {
        mikeun "Wilujeng sumping, abdi " + ieu.ngaran + 
               ", umur abdi " + ieu.umur + " taun.";
    }
    
    // Method cek dewasa
    umum bener_salah dewasa() {
        mikeun ieu.umur >= 17;
    }
}

// Kelas untuk demo
umum kelas DemoJalmi {
    umum statis void main(teks[] args) {
        // Buat objek
        Jalmi jalmi1 = anyar Jalmi("Siti Nurhaliza", 20);
        
        // Gunakan method
        System.out.println(jalmi1.salam());
        System.out.println("Dewasa: " + jalmi1.dewasa());
        
        // Ubah data
        jalmi1.setUmur(25);
        System.out.println("Umur anyar: " + jalmi1.getUmur());
    }
}
```

### 5. Inheritance (Turunan)

```sunda
// Kelas induk
umum kelas Sato {
    dilindungi teks ngaran;
    
    umum Sato(teks ngaran) {
        ieu.ngaran = ngaran;
    }
    
    umum void sora() {
        System.out.println(ngaran + " ngaluarkeun sora");
    }
}

// Kelas turunan
umum kelas Anjing turunan Sato {
    umum Anjing(teks ngaran) {
        indung(ngaran);  // panggil konstruktor induk
    }
    
    // Override method
    umum void sora() {
        System.out.println(ngaran + " ngaguk: Guk guk!");
    }
    
    // Method tambahan
    umum void lumpat() {
        System.out.println(ngaran + " keur lumpat");
    }
}

umum kelas DemoSato {
    umum statis void main(teks[] args) {
        Anjing anjing = anyar Anjing("Blacky");
        anjing.sora();
        anjing.lumpat();
    }
}
```

### 6. Exception Handling

```sunda
umum kelas ContohException {
    umum statis bilangan bagi(bilangan a, bilangan b) {
        mun (b == 0) {
            lempar anyar ArithmeticException("Teu tiasa dibagi ku nol!");
        }
        mikeun a / b;
    }
    
    umum statis void main(teks[] args) {
        coba {
            bilangan hasil = bagi(10, 0);
            System.out.println("Hasil: " + hasil);
        } tangkep (ArithmeticException e) {
            System.out.println("Kasalahan: " + e.getMessage());
        } ahirna {
            System.out.println("Blok ahirna dieksekusi");
        }
    }
}
```

### 7. Collections (Koleksi)

```sunda
asupkeun java.util.ArrayList;
asupkeun java.util.HashMap;

umum kelas ContohKoleksi {
    umum statis void main(teks[] args) {
        // Daptar (List)
        daptar<teks> buah = anyar ArrayList<>();
        buah.add("Mangga");
        buah.add("Jeruk");
        buah.add("Apel");
        
        System.out.println("Daftar buah:");
        pikeun (teks b : buah) {
            System.out.println("- " + b);
        }
        
        // Peta (Map)
        peta<teks, bilangan> umurJalmi = anyar HashMap<>();
        umurJalmi.put("Asep", 25);
        umurJalmi.put("Siti", 23);
        umurJalmi.put("Dedi", 30);
        
        System.out.println("\nUmur jalmi:");
        pikeun (teks ngaran : umurJalmi.keySet()) {
            System.out.println(ngaran + ": " + umurJalmi.get(ngaran) + " taun");
        }
    }
}
```

## Cara Menggunakan Transpiler

### 1. Transpilasi Manual

```bash
# Transpile file tunggal
python src/sundalang_transpiler.py input.sunda output.java

# Transpile dengan nama otomatis
python src/sundalang_transpiler.py input.sunda
```

### 2. Menggunakan Launcher Script

```bash
# Windows
sundalang.bat program.sunda

# Unix/Linux/Mac
./sundalang program.sunda
```

### 3. Testing Batch

```bash
# Test semua contoh
python test_transpiler.py

# Lihat mapping kata kunci
python test_transpiler.py mapping

# Buat contoh sederhana
python test_transpiler.py sample
```

## Tips dan Best Practices

### 1. Penamaan
- Gunakan nama yang deskriptif dalam bahasa Sunda
- Ikuti konvensi camelCase untuk variabel dan method
- Gunakan PascalCase untuk nama kelas

### 2. Struktur Kode
- Selalu gunakan package untuk organisasi kode
- Pisahkan kelas dalam file terpisah jika kompleks
- Tambahkan komentar untuk menjelaskan logika

### 3. Error Handling
- Gunakan exception handling untuk kode yang berisiko
- Berikan pesan error yang jelas dalam bahasa Sunda

### 4. Performance
- SundaLang dikompilasi ke Java bytecode, sehingga performanya setara Java
- Gunakan koleksi yang tepat (ArrayList vs LinkedList, HashMap vs TreeMap)

## Troubleshooting

### Error Umum

1. **File not found**
   - Pastikan path file benar
   - Gunakan absolute path jika perlu

2. **Compilation error**
   - Periksa sintaks SundaLang
   - Pastikan semua kurung kurawal seimbang
   - Periksa nama package dan struktur direktori

3. **Runtime error**
   - Periksa classpath saat menjalankan Java
   - Pastikan struktur direktori sesuai package

### Debugging

1. Gunakan `System.out.println()` untuk debug
2. Periksa hasil transpilasi di direktori `output/`
3. Compile Java secara manual untuk melihat error detail

## Kontribusi

SundaLang adalah proyek open source. Kontribusi sangat diterima:

1. Perbaikan kata kunci yang lebih natural
2. Penambahan fitur bahasa
3. Perbaikan bug
4. Dokumentasi dan tutorial
5. Contoh program

## Roadmap

- [x] Fase 1: Transpiler dasar
- [ ] Fase 2: Standard library Sunda
- [ ] Fase 3: IDE support (VSCode extension)
- [ ] Fase 4: Debugger integration
- [ ] Fase 5: Package manager

---

**Hatur nuhun** sudah menggunakan SundaLang! 🎉

Untuk pertanyaan dan dukungan, silakan buat issue di repository GitHub.