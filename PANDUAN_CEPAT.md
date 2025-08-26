# 🚀 Panduan Cepat SundaLang

## Cara Menggunakan SundaLang dalam 3 Langkah Mudah

### 1️⃣ Buat File Program (.sunda)

Buat file dengan ekstensi `.sunda`, contoh: `program_saya.sunda`

```sundalang
paket belajar.sunda;

umum kelas ProgramSaya {
    umum statis void utama(teks[] args) {
        System.out.println("Hello dari SundaLang!");
        
        wilangan angka = 10;
        teks ngaran = "Budi";
        
        upami (angka > 5) {
            System.out.println(ngaran + " boga angka gedé!");
        }
    }
}
```

### 2️⃣ Jalankan dengan Script Launcher

```bash
.\jalankan_sundalang.bat nama_file.sunda
```

**Contoh:**
```bash
.\jalankan_sundalang.bat program_saya.sunda
```

### 3️⃣ Lihat Hasilnya! ✨

Script akan otomatis:
- ✅ Transpilasi SundaLang ke Java
- ✅ Buat struktur direktori package
- ✅ Kompilasi ke bytecode
- ✅ Jalankan program

## 📝 Contoh Program yang Sudah Tersedia

### Program Hello World
```bash
.\jalankan_sundalang.bat contoh_sederhana.sunda
```

### Program Kalkulator
```bash
.\jalankan_sundalang.bat kalkulator.sunda
```

## 🔑 Kata Kunci Penting SundaLang

| SundaLang | Java | Keterangan |
|-----------|------|------------|
| `paket` | `package` | Deklarasi package |
| `umum` | `public` | Akses modifier |
| `kelas` | `class` | Deklarasi class |
| `utama` | `main` | Method main |
| `teks` | `String` | Tipe data string |
| `wilangan` | `int` | Tipe data integer |
| `desimal` | `float` | Tipe data float |
| `leres_lepat` | `boolean` | Tipe data boolean |
| `upami` | `if` | Kondisi if |
| `tapi` | `else` | Kondisi else |
| `pikeun` | `for` | Loop for |
| `bari` | `while` | Loop while |
| `leres` | `true` | Boolean true |
| `lepat` | `false` | Boolean false |

## 🎯 Tips Cepat

1. **Nama File**: Gunakan huruf kecil untuk nama file (contoh: `program_saya.sunda`)
2. **Nama Class**: Akan otomatis dikapitalisasi (contoh: `ProgramSaya`)
3. **Package**: Selalu gunakan `paket belajar.sunda;` untuk konsistensi
4. **Encoding**: Pastikan file UTF-8 untuk karakter Sunda

## ❗ Troubleshooting Cepat

**Error kompilasi?** 
- Pastikan nama class sesuai dengan nama file
- Cek sintaks SundaLang

**Program tidak jalan?**
- Pastikan Java terinstall
- Cek struktur package

## 📚 Dokumentasi Lengkap

- `TUTORIAL.md` - Tutorial lengkap SundaLang
- `CARA_PENGGUNAAN.md` - Panduan detail penggunaan
- `examples/` - Folder contoh program

---

**Selamat coding dengan SundaLang! 🌟**

*Bahasa pemrograman Sunda untuk semua*