# 🌟 Cara Menggunakan SundaLang - Panduan Praktis

## 📋 Langkah-langkah Menggunakan SundaLang

### 1. Membuat File Program SundaLang

Buat file dengan ekstensi `.sunda`, contoh: `program_saya.sunda`

```sundalang
// Contoh program sederhana
paket belajar.sunda;

umum kelas ProgramSaya {
    umum statis void utama(teks[] args) {
        System.out.println("Wilujeng Sumping ka SundaLang!");
        
        // Variabel
        teks ngaran = "Budi";
        wilangan umur = 25;
        
        // Kondisi
        upami (umur >= 17) {
            System.out.println(ngaran + " geus dewasa");
        } tapi {
            System.out.println(ngaran + " can budak");
        }
    }
}
```

### 2. Cara Menjalankan Program

#### Metode 1: Menggunakan Script Launcher (Termudah)
```bash
# Jalankan dengan script otomatis
jalankan_sundalang.bat nama_file.sunda

# Contoh:
jalankan_sundalang.bat contoh_sederhana.sunda
```

#### Metode 2: Manual Step-by-Step
```bash
# 1. Transpilasi SundaLang ke Java
python src/sundalang_transpiler.py nama_file.sunda

# 2. Buat struktur direktori package (jika ada)
mkdir -p nama/package/directory

# 3. Pindahkan file Java ke direktori yang sesuai
move nama_file.java nama/package/directory/NamaKelas.java

# 4. Kompilasi Java
javac nama/package/directory/NamaKelas.java

# 5. Jalankan program
java -cp . nama.package.directory.NamaKelas
```

### 3. Contoh Lengkap dengan Output

**File: `hello_world.sunda`**
```sundalang
paket demo;

umum kelas HelloWorld {
    umum statis void utama(teks[] args) {
        System.out.println("=== Demo SundaLang ===");
        
        teks pesan = "Kumaha damang?";
        wilangan angka = 2024;
        
        System.out.println(pesan);
        System.out.println("Taun: " + angka);
        
        pikeun (wilangan i = 1; i <= 3; i++) {
            System.out.println("Hitungan: " + i);
        }
    }
}
```

**Menjalankan:**
```bash
jalankan_sundalang.bat hello_world.sunda
```

**Output:**
```
=== Demo SundaLang ===
Kumaha damang?
Taun: 2024
Hitungan: 1
Hitungan: 2
Hitungan: 3
```

## 🔑 Kata Kunci SundaLang Penting

### Struktur Dasar
- `paket` → `package` (deklarasi package)
- `lebetkeun` → `import` (import library)
- `umum` → `public` (akses modifier)
- `pribadi` → `private`
- `kelas` → `class`
- `utama` → `main` (method main)

### Tipe Data
- `teks` → `String`
- `wilangan` → `int`
- `desimal` → `float`
- `leres_lepat` → `boolean`
- `leres` → `true`
- `lepat` → `false`

### Kontrol Flow
- `upami` → `if`
- `tapi` → `else`
- `pikeun` → `for`
- `bari` → `while`
- `pilih` → `switch`
- `kasus` → `case`

### Operator Logika
- `jeung` → `&&` (dan)
- `atawa` → `||` (atau)
- `henteu` → `!` (tidak)

## 📁 Struktur Project

```
tes3 bahasa coding sunda/
├── src/
│   └── sundalang_transpiler.py    # Transpiler utama
├── examples/
│   ├── Hello.sunda               # Contoh program
│   └── ContohBaru.sunda         # Contoh dengan fitur baru
├── docs/
│   └── TUTORIAL.md              # Tutorial lengkap
├── jalankan_sundalang.bat       # Script launcher
├── contoh_sederhana.sunda       # Contoh yang baru dibuat
└── CARA_PENGGUNAAN.md          # File ini
```

## 🚀 Tips Penggunaan

1. **Nama File**: Gunakan nama file yang sama dengan nama class
2. **Package**: Jika menggunakan package, buat struktur direktori yang sesuai
3. **Encoding**: Pastikan file disimpan dalam encoding UTF-8
4. **Java**: Pastikan Java SDK terinstall di sistem

## ❗ Troubleshooting

### Error: "class X is public, should be declared in a file named X.java"
**Solusi**: Rename file Java agar sesuai dengan nama class

### Error: "package does not exist"
**Solusi**: Buat struktur direktori yang sesuai dengan deklarasi package

### Error: "NoClassDefFoundError"
**Solusi**: Jalankan dengan classpath yang benar: `java -cp . package.ClassName`

## 📚 Contoh Program Lainnya

Lihat folder `examples/` untuk contoh program yang lebih kompleks:
- `Hello.sunda` - Program Hello World
- `ContohBaru.sunda` - Fitur OOP dan exception handling

## 🎯 Selamat Coding dengan SundaLang!

SundaLang memungkinkan Anda belajar pemrograman dengan bahasa Sunda yang familiar. Selamat berkreasi!