# SundaLang - Bahasa Pemrograman Berbasis Bahasa Sunda

SundaLang adalah bahasa pemrograman berorientasi objek yang menggunakan kata kunci berbahasa Sunda, dirancang setara dengan Java dan dapat dikompilasi ke JVM.

## Fitur Utama

- **Sintaks Sunda Natural**: Menggunakan kata kunci bahasa Sunda yang mudah dipahami
- **Kompatibilitas JVM**: Transpile ke Java source code atau langsung ke bytecode
- **OOP Lengkap**: Mendukung class, interface, inheritance, polymorphism, generics
- **Exception Handling**: Sistem penanganan error yang robust
- **Interoperabilitas Java**: Dapat menggunakan library Java secara langsung

## Kata Kunci Utama

| SundaLang | Java | Arti |
|-----------|------|------|
| `paket` | `package` | Paket |
| `asupkeun` | `import` | Import |
| `kelas` | `class` | Kelas |
| `antarmuka` | `interface` | Interface |
| `umum` | `public` | Public |
| `pribadi` | `private` | Private |
| `anyar` | `new` | New |
| `mun` | `if` | Jika |
| `sanes` | `else` | Selain |
| `pikeun` | `for` | Untuk |
| `samentawis` | `while` | Selama |
| `mikeun` | `return` | Kembalikan |
| `ieu` | `this` | Ini |

## Tipe Data

| SundaLang | Java | Arti |
|-----------|------|------|
| `bilangan` | `int` | Bilangan bulat |
| `teks` | `String` | Teks/String |
| `bener_salah` | `boolean` | Boolean |
| `pecah` | `float` | Bilangan pecahan |
| `daptar<T>` | `List<T>` | Daftar/List |

## Contoh Program

### Hello World
```sunda
umum kelas Hello {
    umum statis void main(teks[] args) {
        System.out.println("Wilujeng Sumping ka SundaLang!");
    }
}
```

### Kelas Sederhana
```sunda
umum kelas Jalmi {
    pribadi teks ngaran;
    umum bilangan umur;

    umum Jalmi(teks ngaran, bilangan umur) {
        ieu.ngaran = ngaran;
        ieu.umur = umur;
    }

    umum teks salam() {
        mikeun "Wilujeng sumping, " + ieu.ngaran;
    }
}
```

## Struktur Proyek

```
sundalang/
├── grammar/           # ANTLR grammar files
├── src/              # Source code transpiler
├── examples/         # Contoh program SundaLang
├── stdlib/           # Standard library
└── docs/             # Dokumentasi
```

## Instalasi & Penggunaan

1. Clone repository ini
2. Install Java 8+ dan ANTLR 4
3. Compile grammar: `antlr4 SundaLang.g4`
4. Compile transpiler: `javac *.java`
5. Jalankan: `java SundaLangCompiler input.sunda`

## Roadmap

- [x] Fase 0: Persiapan dan desain
- [ ] Fase 1: Proof-of-Concept Transpiler
- [ ] Fase 2: Standard Library
- [ ] Fase 3: Bytecode Generation
- [ ] Fase 4: IDE Support
- [ ] Fase 5: Ekosistem dan Testing

## Kontribusi

Kami menerima kontribusi untuk pengembangan SundaLang. Silakan buat issue atau pull request.

## Lisensi

MIT License - lihat file LICENSE untuk detail.