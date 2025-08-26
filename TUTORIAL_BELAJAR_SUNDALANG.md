# 📚 Tutorial Lengkap Belajar SundaLang

## 🎯 Daftar Isi
1. [Pengenalan SundaLang](#pengenalan)
2. [Persiapan dan Instalasi](#instalasi)
3. [Program Pertama](#program-pertama)
4. [Sintaks Dasar](#sintaks-dasar)
5. [Tipe Data](#tipe-data)
6. [Variabel dan Konstanta](#variabel)
7. [Operator](#operator)
8. [Kontrol Flow](#kontrol-flow)
9. [Fungsi dan Method](#fungsi)
10. [Object-Oriented Programming](#oop)
11. [Exception Handling](#exception)
12. [Latihan dan Project](#latihan)
13. [Tips dan Best Practices](#tips)

---

## 🌟 Pengenalan SundaLang {#pengenalan}

**SundaLang** adalah bahasa pemrograman berbasis Java yang menggunakan kata kunci dalam bahasa Sunda. Bahasa ini dirancang untuk:

- 🎓 **Pembelajaran**: Memudahkan pemahaman konsep pemrograman dengan bahasa yang familiar
- 🏛️ **Pelestarian Budaya**: Menjaga dan mempromosikan bahasa Sunda
- 🚀 **Aksesibilitas**: Membuat pemrograman lebih mudah dipahami oleh penutur bahasa Sunda

### Keunggulan SundaLang:
- ✅ Sintaks familiar dalam bahasa Sunda
- ✅ Kompatibel dengan Java (transpilasi ke Java)
- ✅ Mendukung OOP lengkap
- ✅ Error handling yang baik
- ✅ Tool launcher otomatis

---

## ⚙️ Persiapan dan Instalasi {#instalasi}

### Prasyarat:
1. **Java Development Kit (JDK)** versi 8 atau lebih baru
2. **Python 3.x** untuk transpiler
3. **Text Editor** (VS Code, Notepad++, dll.)

### Verifikasi Instalasi:
```bash
# Cek Java
java -version
javac -version

# Cek Python
python --version
```

### Setup SundaLang:
1. Download atau clone project SundaLang
2. Buka terminal di folder project
3. Siap untuk coding!

---

## 👋 Program Pertama {#program-pertama}

### Hello World dalam SundaLang

Buat file `hello.sunda`:

```sundalang
paket belajar.sunda;

umum kelas Hello {
    umum statis void utama(teks[] args) {
        System.out.println("Wilujeng Sumping ka SundaLang!");
        System.out.println("Ieu program munggaran abdi!");
    }
}
```

### Menjalankan Program:
```bash
.\jalankan_sundalang.bat hello.sunda
```

### Output:
```
Wilujeng Sumping ka SundaLang!
Ieu program munggaran abdi!
```

---

## 📝 Sintaks Dasar {#sintaks-dasar}

### Struktur Program SundaLang:

```sundalang
// Komentar satu baris
/* Komentar
   multi baris */

paket nama.paket;           // Deklarasi package
lebetkeun java.util.*;      // Import library

umum kelas NamaKelas {
    // Isi class
    
    umum statis void utama(teks[] args) {
        // Method main - titik awal program
    }
}
```

### Aturan Penamaan:
- **Class**: Huruf kapital di awal (contoh: `NamaKelas`)
- **Variable**: Huruf kecil (contoh: `namaVariabel`)
- **Konstanta**: Huruf kapital semua (contoh: `NAMA_KONSTANTA`)
- **Package**: Huruf kecil dengan titik (contoh: `belajar.sunda`)

---

## 🔢 Tipe Data {#tipe-data}

### Tipe Data Primitif:

| SundaLang | Java | Keterangan | Contoh |
|-----------|------|------------|--------|
| `wilangan` | `int` | Bilangan bulat | `25` |
| `desimal` | `float` | Bilangan desimal | `3.14f` |
| `gedé` | `long` | Bilangan bulat besar | `1000000L` |
| `leutik` | `byte` | Bilangan kecil | `127` |
| `pondok` | `short` | Bilangan pendek | `32000` |
| `ganda` | `double` | Desimal presisi ganda | `3.14159` |
| `karakter` | `char` | Karakter tunggal | `'A'` |
| `leres_lepat` | `boolean` | True/False | `leres`, `lepat` |

### Tipe Data Objek:

| SundaLang | Java | Keterangan |
|-----------|------|------------|
| `teks` | `String` | Teks/string |
| `daptar` | `List` | Daftar/array dinamis |
| `peta` | `Map` | Key-value pairs |

### Contoh Penggunaan:

```sundalang
paket belajar.sunda;

umum kelas TipeData {
    umum statis void utama(teks[] args) {
        // Tipe data primitif
        wilangan umur = 25;
        desimal tinggi = 170.5f;
        leres_lepat mahasiswa = leres;
        karakter grade = 'A';
        
        // Tipe data objek
        teks ngaran = "Budi Santoso";
        
        // Tampilkan
        System.out.println("Ngaran: " + ngaran);
        System.out.println("Umur: " + umur);
        System.out.println("Tinggi: " + tinggi + " cm");
        System.out.println("Mahasiswa: " + mahasiswa);
        System.out.println("Grade: " + grade);
    }
}
```

---

## 📦 Variabel dan Konstanta {#variabel}

### Deklarasi Variabel:

```sundalang
// Deklarasi dengan inisialisasi
teks ngaran = "Sunda";
wilangan angka = 100;

// Deklarasi tanpa inisialisasi
desimal nilai;
nilai = 85.5f;

// Multiple declaration
wilangan a = 1, b = 2, c = 3;
```

### Konstanta:

```sundalang
// Konstanta (final)
statis ahir wilangan MAX_NILAI = 100;
statis ahir teks NGARAN_APLIKASI = "SundaLang";
```

### Scope Variabel:

```sundalang
umum kelas ScopeContoh {
    // Variabel class (global)
    pribadi statis wilangan hitungan = 0;
    
    umum statis void utama(teks[] args) {
        // Variabel lokal
        wilangan lokal = 10;
        
        upami (lokal > 5) {
            // Variabel block
            teks pesan = "Gedé";
            System.out.println(pesan);
        }
        // pesan tidak bisa diakses di sini
    }
}
```

---

## ➕ Operator {#operator}

### Operator Aritmatika:

| Operator | Keterangan | Contoh |
|----------|------------|--------|
| `+` | Tambah | `a + b` |
| `-` | Kurang | `a - b` |
| `*` | Kali | `a * b` |
| `/` | Bagi | `a / b` |
| `%` | Modulo (sisa bagi) | `a % b` |
| `++` | Increment | `a++` |
| `--` | Decrement | `a--` |

### Operator Perbandingan:

| Operator | Keterangan | Contoh |
|----------|------------|--------|
| `==` | Sama dengan | `a == b` |
| `!=` | Tidak sama | `a != b` |
| `>` | Lebih besar | `a > b` |
| `<` | Lebih kecil | `a < b` |
| `>=` | Lebih besar sama dengan | `a >= b` |
| `<=` | Lebih kecil sama dengan | `a <= b` |

### Operator Logika:

| SundaLang | Java | Keterangan | Contoh |
|-----------|------|------------|--------|
| `jeung` | `&&` | Dan (AND) | `a > 5 jeung b < 10` |
| `atawa` | `\|\|` | Atau (OR) | `a == 1 atawa b == 2` |
| `henteu` | `!` | Tidak (NOT) | `henteu (a > b)` |

### Contoh Penggunaan:

```sundalang
paket belajar.sunda;

umum kelas OperatorContoh {
    umum statis void utama(teks[] args) {
        wilangan a = 10;
        wilangan b = 3;
        
        // Aritmatika
        System.out.println("Tambah: " + (a + b));
        System.out.println("Kurang: " + (a - b));
        System.out.println("Kali: " + (a * b));
        System.out.println("Bagi: " + (a / b));
        System.out.println("Modulo: " + (a % b));
        
        // Perbandingan
        System.out.println("a > b: " + (a > b));
        System.out.println("a == b: " + (a == b));
        
        // Logika
        leres_lepat hasil1 = (a > 5) jeung (b < 5);
        leres_lepat hasil2 = (a == 1) atawa (b == 3);
        
        System.out.println("Hasil AND: " + hasil1);
        System.out.println("Hasil OR: " + hasil2);
    }
}
```

---

## 🔄 Kontrol Flow {#kontrol-flow}

### 1. Kondisi IF-ELSE:

```sundalang
// If sederhana
upami (kondisi) {
    // kode jika kondisi benar
}

// If-else
upami (kondisi) {
    // kode jika kondisi benar
} tapi {
    // kode jika kondisi salah
}

// If-else if
upami (kondisi1) {
    // kode untuk kondisi1
} tapi upami (kondisi2) {
    // kode untuk kondisi2
} tapi {
    // kode default
}
```

### Contoh IF-ELSE:

```sundalang
paket belajar.sunda;

umum kelas KondisiContoh {
    umum statis void utama(teks[] args) {
        wilangan nilai = 85;
        
        upami (nilai >= 90) {
            System.out.println("Grade A - Alus pisan!");
        } tapi upami (nilai >= 80) {
            System.out.println("Grade B - Alus!");
        } tapi upami (nilai >= 70) {
            System.out.println("Grade C - Cukup");
        } tapi {
            System.out.println("Grade D - Kudu diajar deui");
        }
        
        // Kondisi dengan operator logika
        wilangan umur = 20;
        leres_lepat mahasiswa = leres;
        
        upami (umur >= 17 jeung mahasiswa) {
            System.out.println("Bisa milih dina Pemilu!");
        }
    }
}
```

### 2. Switch-Case:

```sundalang
pilih (variabel) {
    kasus nilai1:
        // kode untuk nilai1
        eureun;
    kasus nilai2:
        // kode untuk nilai2
        eureun;
    bawaan:
        // kode default
        eureun;
}
```

### Contoh Switch:

```sundalang
paket belajar.sunda;

umum kelas SwitchContoh {
    umum statis void utama(teks[] args) {
        wilangan poé = 3;
        
        pilih (poé) {
            kasus 1:
                System.out.println("Senén");
                eureun;
            kasus 2:
                System.out.println("Salasa");
                eureun;
            kasus 3:
                System.out.println("Rebo");
                eureun;
            kasus 4:
                System.out.println("Kemis");
                eureun;
            kasus 5:
                System.out.println("Jumaah");
                eureun;
            bawaan:
                System.out.println("Poé libur");
                eureun;
        }
    }
}
```

### 3. Loop FOR:

```sundalang
// For loop standar
pikeun (inisialisasi; kondisi; increment) {
    // kode yang diulang
}

// Enhanced for (for-each)
pikeun (tipe item : koleksi) {
    // kode untuk setiap item
}
```

### Contoh FOR Loop:

```sundalang
paket belajar.sunda;

umum kelas ForLoopContoh {
    umum statis void utama(teks[] args) {
        // For loop biasa
        System.out.println("Hitung ti 1 nepi ka 5:");
        pikeun (wilangan i = 1; i <= 5; i++) {
            System.out.println("Angka: " + i);
        }
        
        // Tabel perkalian
        System.out.println("\nTabel perkalian 3:");
        pikeun (wilangan i = 1; i <= 10; i++) {
            wilangan hasil = 3 * i;
            System.out.println("3 x " + i + " = " + hasil);
        }
        
        // Nested loop
        System.out.println("\nPola bintang:");
        pikeun (wilangan baris = 1; baris <= 5; baris++) {
            pikeun (wilangan kolom = 1; kolom <= baris; kolom++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
```

### 4. Loop WHILE:

```sundalang
// While loop
bari (kondisi) {
    // kode yang diulang
}

// Do-while loop
lakukeun {
    // kode yang diulang
} bari (kondisi);
```

### Contoh WHILE Loop:

```sundalang
paket belajar.sunda;

umum kelas WhileLoopContoh {
    umum statis void utama(teks[] args) {
        // While loop
        wilangan hitungan = 1;
        System.out.println("While loop:");
        bari (hitungan <= 3) {
            System.out.println("Hitungan: " + hitungan);
            hitungan++;
        }
        
        // Do-while loop
        wilangan angka = 1;
        System.out.println("\nDo-while loop:");
        lakukeun {
            System.out.println("Angka: " + angka);
            angka++;
        } bari (angka <= 3);
    }
}
```

---

## 🔧 Fungsi dan Method {#fungsi}

### Deklarasi Method:

```sundalang
// Method tanpa return
umum statis void namaMethod() {
    // kode method
}

// Method dengan parameter
umum statis void namaMethod(tipe parameter1, tipe parameter2) {
    // kode method
}

// Method dengan return
umum statis tipeReturn namaMethod(parameter) {
    // kode method
    balik nilai;
}
```

### Contoh Method:

```sundalang
paket belajar.sunda;

umum kelas MethodContoh {
    // Method untuk salam
    umum statis void salam() {
        System.out.println("Wilujeng Sumping!");
    }
    
    // Method dengan parameter
    umum statis void salamNgaran(teks ngaran) {
        System.out.println("Wilujeng Sumping, " + ngaran + "!");
    }
    
    // Method dengan return
    umum statis wilangan tambah(wilangan a, wilangan b) {
        wilangan hasil = a + b;
        balik hasil;
    }
    
    // Method untuk cek genap/ganjil
    umum statis leres_lepat genap(wilangan angka) {
        balik (angka % 2 == 0);
    }
    
    // Method untuk faktorial
    umum statis wilangan faktorial(wilangan n) {
        upami (n <= 1) {
            balik 1;
        } tapi {
            balik n * faktorial(n - 1);
        }
    }
    
    umum statis void utama(teks[] args) {
        // Panggil method
        salam();
        salamNgaran("Budi");
        
        // Method dengan return
        wilangan hasil = tambah(5, 3);
        System.out.println("5 + 3 = " + hasil);
        
        // Cek genap/ganjil
        wilangan angka = 7;
        upami (genap(angka)) {
            System.out.println(angka + " genap");
        } tapi {
            System.out.println(angka + " ganjil");
        }
        
        // Faktorial
        wilangan n = 5;
        wilangan fact = faktorial(n);
        System.out.println("Faktorial " + n + " = " + fact);
    }
}
```

---

## 🏗️ Object-Oriented Programming {#oop}

### 1. Class dan Object:

```sundalang
// Definisi class
umum kelas NamaKelas {
    // Atribut (field)
    pribadi tipe atribut1;
    pribadi tipe atribut2;
    
    // Constructor
    umum NamaKelas(parameter) {
        // inisialisasi
    }
    
    // Method
    umum tipeReturn namaMethod() {
        // kode method
    }
}
```

### Contoh Class Sederhana:

```sundalang
paket belajar.sunda;

// Class Jalmi (Person)
kelas Jalmi {
    // Atribut pribadi
    pribadi teks ngaran;
    pribadi wilangan umur;
    pribadi teks alamat;
    
    // Constructor
    umum Jalmi(teks ngaran, wilangan umur, teks alamat) {
        ieu.ngaran = ngaran;
        ieu.umur = umur;
        ieu.alamat = alamat;
    }
    
    // Getter methods
    umum teks getNgaran() {
        balik ngaran;
    }
    
    umum wilangan getUmur() {
        balik umur;
    }
    
    umum teks getAlamat() {
        balik alamat;
    }
    
    // Setter methods
    umum void setNgaran(teks ngaran) {
        ieu.ngaran = ngaran;
    }
    
    umum void setUmur(wilangan umur) {
        upami (umur >= 0) {
            ieu.umur = umur;
        }
    }
    
    // Method untuk menampilkan info
    umum void tampilkanInfo() {
        System.out.println("=== Info Jalmi ===");
        System.out.println("Ngaran: " + ngaran);
        System.out.println("Umur: " + umur + " taun");
        System.out.println("Alamat: " + alamat);
    }
    
    // Method untuk cek dewasa
    umum leres_lepat dewasa() {
        balik umur >= 17;
    }
}

// Class utama
umum kelas OOPContoh {
    umum statis void utama(teks[] args) {
        // Buat objek
        Jalmi jalmi1 = anyar Jalmi("Budi Santoso", 25, "Bandung");
        Jalmi jalmi2 = anyar Jalmi("Siti Nurhaliza", 16, "Jakarta");
        
        // Gunakan objek
        jalmi1.tampilkanInfo();
        System.out.println("Dewasa: " + jalmi1.dewasa());
        
        System.out.println();
        
        jalmi2.tampilkanInfo();
        System.out.println("Dewasa: " + jalmi2.dewasa());
        
        // Ubah data
        jalmi2.setUmur(18);
        System.out.println("\nSetelah ulang tahun:");
        jalmi2.tampilkanInfo();
        System.out.println("Dewasa: " + jalmi2.dewasa());
    }
}
```

### 2. Inheritance (Pewarisan):

```sundalang
paket belajar.sunda;

// Parent class
kelas Jalmi {
    dilindungi teks ngaran;
    dilindungi wilangan umur;
    
    umum Jalmi(teks ngaran, wilangan umur) {
        ieu.ngaran = ngaran;
        ieu.umur = umur;
    }
    
    umum void perkenalan() {
        System.out.println("Nami abdi " + ngaran + ", umur " + umur + " taun.");
    }
}

// Child class
kelas Murid turunan Jalmi {
    pribadi teks sakola;
    pribadi wilangan tingkat;
    
    umum Murid(teks ngaran, wilangan umur, teks sakola, wilangan tingkat) {
        super(ngaran, umur);  // Panggil constructor parent
        ieu.sakola = sakola;
        ieu.tingkat = tingkat;
    }
    
    // Override method parent
    @Override
    umum void perkenalan() {
        super.perkenalan();  // Panggil method parent
        System.out.println("Abdi murid di " + sakola + ", tingkat " + tingkat + ".");
    }
    
    umum void belajar() {
        System.out.println(ngaran + " nuju diajar.");
    }
}

// Child class lain
kelas Guru turunan Jalmi {
    pribadi teks mataPelajaran;
    pribadi wilangan pengalaman;
    
    umum Guru(teks ngaran, wilangan umur, teks mataPelajaran, wilangan pengalaman) {
        super(ngaran, umur);
        ieu.mataPelajaran = mataPelajaran;
        ieu.pengalaman = pengalaman;
    }
    
    @Override
    umum void perkenalan() {
        super.perkenalan();
        System.out.println("Abdi guru " + mataPelajaran + ", pangalaman " + pengalaman + " taun.");
    }
    
    umum void ngajar() {
        System.out.println(ngaran + " nuju ngajar " + mataPelajaran + ".");
    }
}

// Class utama
umum kelas InheritanceContoh {
    umum statis void utama(teks[] args) {
        // Buat objek
        Jalmi jalmi = anyar Jalmi("Asep", 30);
        Murid murid = anyar Murid("Budi", 16, "SMA Negeri 1", 10);
        Guru guru = anyar Guru("Ibu Sari", 35, "Matematika", 10);
        
        // Panggil method
        System.out.println("=== Perkenalan ===");
        jalmi.perkenalan();
        System.out.println();
        
        murid.perkenalan();
        murid.belajar();
        System.out.println();
        
        guru.perkenalan();
        guru.ngajar();
    }
}
```

---

## ⚠️ Exception Handling {#exception}

### Try-Catch-Finally:

```sundalang
coba {
    // kode yang mungkin error
} tangkep (TipeException e) {
    // handle exception
} tungtungna {
    // kode yang selalu dijalankan
}
```

### Contoh Exception Handling:

```sundalang
paket belajar.sunda;

umum kelas ExceptionContoh {
    umum statis void utama(teks[] args) {
        // Contoh 1: Division by zero
        System.out.println("=== Contoh 1: Pembagian ===");
        coba {
            wilangan a = 10;
            wilangan b = 0;
            wilangan hasil = a / b;  // Error: division by zero
            System.out.println("Hasil: " + hasil);
        } tangkep (ArithmeticException e) {
            System.out.println("Error: Teu bisa dibagi ku nol!");
            System.out.println("Pesan error: " + e.getMessage());
        }
        
        // Contoh 2: Array index out of bounds
        System.out.println("\n=== Contoh 2: Array ===");
        coba {
            wilangan[] angka = {1, 2, 3, 4, 5};
            System.out.println("Elemen ka-10: " + angka[10]);  // Error: index out of bounds
        } tangkep (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Index array teu aya!");
            System.out.println("Pesan error: " + e.getMessage());
        }
        
        // Contoh 3: Multiple catch
        System.out.println("\n=== Contoh 3: Multiple Catch ===");
        coba {
            teks teks = kosong;  // null
            System.out.println("Panjang teks: " + teks.length());  // NullPointerException
        } tangkep (NullPointerException e) {
            System.out.println("Error: Teks kosong (null)!");
        } tangkep (Exception e) {
            System.out.println("Error umum: " + e.getMessage());
        } tungtungna {
            System.out.println("Blok finally selalu dijalankan.");
        }
        
        // Contoh 4: Custom method dengan exception
        System.out.println("\n=== Contoh 4: Method dengan Exception ===");
        coba {
            wilangan hasil = bagi(10, 2);
            System.out.println("10 / 2 = " + hasil);
            
            hasil = bagi(10, 0);  // Akan throw exception
            System.out.println("10 / 0 = " + hasil);
        } tangkep (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    // Method yang throw exception
    umum statis wilangan bagi(wilangan a, wilangan b) throws IllegalArgumentException {
        upami (b == 0) {
            throw anyar IllegalArgumentException("Pembagi teu boleh nol!");
        }
        balik a / b;
    }
}
```

---

## 🎯 Latihan dan Project {#latihan}

### Latihan 1: Kalkulator Sederhana

```sundalang
paket belajar.sunda;

umum kelas KalkulatorSederhana {
    umum statis void utama(teks[] args) {
        System.out.println("=== KALKULATOR SUNDALANG ===");
        
        desimal angka1 = 15.5f;
        desimal angka2 = 4.2f;
        
        System.out.println("Angka 1: " + angka1);
        System.out.println("Angka 2: " + angka2);
        System.out.println();
        
        // Operasi matematika
        System.out.println("=== HASIL OPERASI ===");
        System.out.println("Tambah: " + tambah(angka1, angka2));
        System.out.println("Kurang: " + kurang(angka1, angka2));
        System.out.println("Kali: " + kali(angka1, angka2));
        System.out.println("Bagi: " + bagi(angka1, angka2));
    }
    
    umum statis desimal tambah(desimal a, desimal b) {
        balik a + b;
    }
    
    umum statis desimal kurang(desimal a, desimal b) {
        balik a - b;
    }
    
    umum statis desimal kali(desimal a, desimal b) {
        balik a * b;
    }
    
    umum statis desimal bagi(desimal a, desimal b) {
        upami (b != 0) {
            balik a / b;
        } tapi {
            System.out.println("Error: Teu bisa dibagi ku nol!");
            balik 0;
        }
    }
}
```

### Latihan 2: Sistem Nilai Mahasiswa

```sundalang
paket belajar.sunda;

kelas Mahasiswa {
    pribadi teks ngaran;
    pribadi teks nim;
    pribadi desimal[] nilai;
    
    umum Mahasiswa(teks ngaran, teks nim) {
        ieu.ngaran = ngaran;
        ieu.nim = nim;
        ieu.nilai = anyar desimal[5];  // 5 mata kuliah
    }
    
    umum void setNilai(wilangan index, desimal nilai) {
        upami (index >= 0 jeung index < ieu.nilai.length) {
            ieu.nilai[index] = nilai;
        }
    }
    
    umum desimal hitungRataRata() {
        desimal total = 0;
        pikeun (desimal n : nilai) {
            total += n;
        }
        balik total / nilai.length;
    }
    
    umum teks getGrade() {
        desimal rata = hitungRataRata();
        upami (rata >= 85) {
            balik "A";
        } tapi upami (rata >= 70) {
            balik "B";
        } tapi upami (rata >= 55) {
            balik "C";
        } tapi upami (rata >= 40) {
            balik "D";
        } tapi {
            balik "E";
        }
    }
    
    umum void tampilkanInfo() {
        System.out.println("=== Info Mahasiswa ===");
        System.out.println("Ngaran: " + ngaran);
        System.out.println("NIM: " + nim);
        System.out.print("Nilai: ");
        pikeun (wilangan i = 0; i < nilai.length; i++) {
            System.out.print(nilai[i]);
            upami (i < nilai.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
        System.out.println("Rata-rata: " + hitungRataRata());
        System.out.println("Grade: " + getGrade());
    }
}

umum kelas SistemNilai {
    umum statis void utama(teks[] args) {
        // Buat mahasiswa
        Mahasiswa mhs1 = anyar Mahasiswa("Budi Santoso", "123456789");
        
        // Set nilai
        mhs1.setNilai(0, 85.5f);  // Matematika
        mhs1.setNilai(1, 78.0f);  // Fisika
        mhs1.setNilai(2, 92.5f);  // Kimia
        mhs1.setNilai(3, 88.0f);  // Biologi
        mhs1.setNilai(4, 76.5f);  // Bahasa
        
        // Tampilkan info
        mhs1.tampilkanInfo();
    }
}
```

### Project: Sistem Perpustakaan Mini

```sundalang
paket belajar.sunda;

// Class Buku
kelas Buku {
    pribadi teks judul;
    pribadi teks penulis;
    pribadi teks isbn;
    pribadi leres_lepat tersedia;
    
    umum Buku(teks judul, teks penulis, teks isbn) {
        ieu.judul = judul;
        ieu.penulis = penulis;
        ieu.isbn = isbn;
        ieu.tersedia = leres;
    }
    
    // Getter methods
    umum teks getJudul() { balik judul; }
    umum teks getPenulis() { balik penulis; }
    umum teks getIsbn() { balik isbn; }
    umum leres_lepat isTersedia() { balik tersedia; }
    
    umum void pinjam() {
        upami (tersedia) {
            tersedia = lepat;
            System.out.println("Buku '" + judul + "' berhasil dipinjam.");
        } tapi {
            System.out.println("Buku '" + judul + "' sedang dipinjam.");
        }
    }
    
    umum void kembalikan() {
        upami (henteu tersedia) {
            tersedia = leres;
            System.out.println("Buku '" + judul + "' berhasil dikembalikan.");
        } tapi {
            System.out.println("Buku '" + judul + "' sudah tersedia.");
        }
    }
    
    umum void tampilkanInfo() {
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("ISBN: " + isbn);
        System.out.println("Status: " + (tersedia ? "Tersedia" : "Dipinjam"));
        System.out.println("---");
    }
}

// Class Perpustakaan
kelas Perpustakaan {
    pribadi Buku[] daftarBuku;
    pribadi wilangan jumlahBuku;
    
    umum Perpustakaan(wilangan kapasitas) {
        daftarBuku = anyar Buku[kapasitas];
        jumlahBuku = 0;
    }
    
    umum void tambahBuku(Buku buku) {
        upami (jumlahBuku < daftarBuku.length) {
            daftarBuku[jumlahBuku] = buku;
            jumlahBuku++;
            System.out.println("Buku '" + buku.getJudul() + "' berhasil ditambahkan.");
        } tapi {
            System.out.println("Perpustakaan sudah penuh!");
        }
    }
    
    umum void tampilkanSemuaBuku() {
        System.out.println("=== DAFTAR BUKU PERPUSTAKAAN ===");
        upami (jumlahBuku == 0) {
            System.out.println("Belum ada buku di perpustakaan.");
        } tapi {
            pikeun (wilangan i = 0; i < jumlahBuku; i++) {
                System.out.println((i + 1) + ". ");
                daftarBuku[i].tampilkanInfo();
            }
        }
    }
    
    umum Buku cariBuku(teks judul) {
        pikeun (wilangan i = 0; i < jumlahBuku; i++) {
            upami (daftarBuku[i].getJudul().equalsIgnoreCase(judul)) {
                balik daftarBuku[i];
            }
        }
        balik kosong;
    }
    
    umum void pinjamBuku(teks judul) {
        Buku buku = cariBuku(judul);
        upami (buku != kosong) {
            buku.pinjam();
        } tapi {
            System.out.println("Buku '" + judul + "' tidak ditemukan.");
        }
    }
    
    umum void kembalikanBuku(teks judul) {
        Buku buku = cariBuku(judul);
        upami (buku != kosong) {
            buku.kembalikan();
        } tapi {
            System.out.println("Buku '" + judul + "' tidak ditemukan.");
        }
    }
}

// Class utama
umum kelas SistemPerpustakaan {
    umum statis void utama(teks[] args) {
        // Buat perpustakaan
        Perpustakaan perpus = anyar Perpustakaan(10);
        
        // Tambah buku
        perpus.tambahBuku(anyar Buku("Laskar Pelangi", "Andrea Hirata", "978-979-22-3274-4"));
        perpus.tambahBuku(anyar Buku("Bumi Manusia", "Pramoedya Ananta Toer", "978-979-22-1234-5"));
        perpus.tambahBuku(anyar Buku("Ayat-Ayat Cinta", "Habiburrahman El Shirazy", "978-979-22-5678-9"));
        
        System.out.println();
        
        // Tampilkan semua buku
        perpus.tampilkanSemuaBuku();
        
        System.out.println();
        
        // Pinjam buku
        perpus.pinjamBuku("Laskar Pelangi");
        perpus.pinjamBuku("Bumi Manusia");
        
        System.out.println();
        
        // Tampilkan lagi
        perpus.tampilkanSemuaBuku();
        
        System.out.println();
        
        // Kembalikan buku
        perpus.kembalikanBuku("Laskar Pelangi");
        
        System.out.println();
        
        // Tampilkan lagi
        perpus.tampilkanSemuaBuku();
    }
}
```

---

## 💡 Tips dan Best Practices {#tips}

### 1. Konvensi Penamaan:
- **Class**: `PascalCase` (contoh: `NamaKelas`)
- **Method/Variable**: `camelCase` (contoh: `namaMethod`)
- **Konstanta**: `UPPER_CASE` (contoh: `MAX_NILAI`)
- **Package**: `lowercase` (contoh: `belajar.sunda`)

### 2. Struktur Kode yang Baik:
```sundalang
// Urutan dalam class:
// 1. Konstanta
// 2. Variabel instance
// 3. Constructor
// 4. Method public
// 5. Method private

umum kelas ContohStruktur {
    // 1. Konstanta
    pribadi statis ahir wilangan MAX_NILAI = 100;
    
    // 2. Variabel instance
    pribadi teks ngaran;
    pribadi wilangan nilai;
    
    // 3. Constructor
    umum ContohStruktur(teks ngaran) {
        ieu.ngaran = ngaran;
    }
    
    // 4. Method public
    umum void setNilai(wilangan nilai) {
        ieu.nilai = validasiNilai(nilai);
    }
    
    umum wilangan getNilai() {
        balik nilai;
    }
    
    // 5. Method private
    pribadi wilangan validasiNilai(wilangan nilai) {
        upami (nilai < 0) balik 0;
        upami (nilai > MAX_NILAI) balik MAX_NILAI;
        balik nilai;
    }
}
```

### 3. Error Handling yang Baik:
```sundalang
// Selalu handle exception yang mungkin terjadi
coba {
    // Kode yang berisiko
    wilangan hasil = bagi(a, b);
} tangkep (ArithmeticException e) {
    // Handle specific exception
    System.out.println("Error pembagian: " + e.getMessage());
} tangkep (Exception e) {
    // Handle general exception
    System.out.println("Error umum: " + e.getMessage());
} tungtungna {
    // Cleanup code
    System.out.println("Operasi selesai.");
}
```

### 4. Komentar yang Efektif:
```sundalang
/**
 * Method untuk menghitung faktorial
 * @param n bilangan yang akan dihitung faktorialnya
 * @return hasil faktorial
 * @throws IllegalArgumentException jika n < 0
 */
umum statis wilangan faktorial(wilangan n) {
    // Validasi input
    upami (n < 0) {
        throw anyar IllegalArgumentException("n harus >= 0");
    }
    
    // Base case untuk rekursi
    upami (n <= 1) {
        balik 1;
    }
    
    // Recursive case
    balik n * faktorial(n - 1);
}
```

### 5. Debugging Tips:
```sundalang
// Gunakan System.out.println untuk debug
System.out.println("Debug: nilai variabel x = " + x);

// Gunakan try-catch untuk menangkap error
coba {
    // kode yang mungkin error
} tangkep (Exception e) {
    System.out.println("Error: " + e.getMessage());
    e.printStackTrace();  // Tampilkan stack trace
}
```

---

## 🎓 Kesimpulan

Selamat! Anda telah mempelajari dasar-dasar SundaLang. Dengan tutorial ini, Anda sudah bisa:

✅ **Memahami sintaks dasar** SundaLang  
✅ **Membuat program sederhana** dengan variabel dan kontrol flow  
✅ **Menggunakan method dan function**  
✅ **Menerapkan konsep OOP** (class, inheritance)  
✅ **Menangani exception** dengan baik  
✅ **Membuat project** yang lebih kompleks  

### 🚀 Langkah Selanjutnya:

1. **Praktik Rutin**: Buat program kecil setiap hari
2. **Eksplorasi Library**: Pelajari Java library yang bisa digunakan
3. **Project Besar**: Buat aplikasi yang lebih kompleks
4. **Komunitas**: Bergabung dengan komunitas programmer Sunda

### 📚 Referensi Tambahan:

- `CARA_PENGGUNAAN.md` - Panduan penggunaan praktis
- `PANDUAN_CEPAT.md` - Referensi cepat
- `examples/` - Contoh program lengkap

---

**Wilujeng coding sareng SundaLang! 🌟**

*Bahasa pemrograman Sunda pikeun sakabéh urang*