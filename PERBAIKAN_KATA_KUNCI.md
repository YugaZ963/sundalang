# Perbaikan Kata Kunci SundaLang

## Kata Kunci yang Diperbaiki

Berdasarkan review terhadap kealamian bahasa Sunda, berikut adalah perbaikan kata kunci yang lebih natural:

### 1. Perbaikan Kata Kunci Utama

| Versi Lama | Versi Baru | Java | Alasan Perbaikan |
|------------|------------|------|------------------|
| `asupkeun` | `lebetkeun` | `import` | Lebih natural untuk "memasukkan" library |
| `mikeun` | `balikkeun` | `return` | Lebih jelas untuk "mengembalikan" nilai |
| `samentawis` | `bari` | `while` | Lebih singkat dan natural |
| `laksanakeun` | `pigawe` | `do` | Lebih Sunda untuk "melakukan" |
| `sakumaha` | `pilih` | `switch` | Lebih jelas untuk memilih kasus |
| `teruskeun` | `tuluykeun` | `continue` | Lebih natural Sunda |
| `eureun` | `stop` | `break` | Tetap menggunakan yang sudah familiar |

### 2. Perbaikan Tipe Data

| Versi Lama | Versi Baru | Java | Alasan Perbaikan |
|------------|------------|------|------------------|
| `bilangan_panjang` | `wilangan_panjang` | `long` | Konsisten dengan "wilangan" |
| `pecah` | `desimal` | `float` | Lebih jelas untuk bilangan desimal |
| `pecah_gede` | `desimal_gede` | `double` | Konsisten dengan desimal |
| `bener_salah` | `leres_lepat` | `boolean` | Lebih Sunda asli |
| `bener` | `leres` | `true` | Lebih Sunda asli |
| `palsu` | `lepat` | `false` | Lebih Sunda asli |

### 3. Perbaikan Access Modifiers

| Versi Lama | Versi Baru | Java | Alasan Perbaikan |
|------------|------------|------|------------------|
| `dilindungi` | `dijaga` | `protected` | Lebih natural |
| `konstanta` | `tetep` | `final` | Lebih Sunda untuk "tetap" |

### 4. Kata Kunci Baru yang Ditambahkan

| SundaLang | Java | Arti |
|-----------|------|------|
| `upami` | `if` | Alternatif untuk `mun` (lebih formal) |
| `lamun` | `if` | Alternatif untuk `mun` (lebih kasual) |
| `tapi` | `else` | Alternatif untuk `sanes` |
| `atawa` | `or` | Atau (untuk operator logika) |
| `jeung` | `and` | Dan (untuk operator logika) |
| `henteu` | `not` | Tidak (untuk negasi) |
| `kosong` | `null` | Kosong/null |
| `aya` | `exists` | Ada/exists |
| `teu_aya` | `not exists` | Tidak ada |

### 5. Kata Kunci untuk OOP yang Diperbaiki

| Versi Lama | Versi Baru | Java | Alasan Perbaikan |
|------------|------------|------|------------------|
| `turunan` | `turun_ti` | `extends` | Lebih jelas "turun dari" |
| `nerapkeun` | `ngalaksanakeun` | `implements` | Lebih natural untuk "melaksanakan" |
| `abstrak` | `teu_lengkep` | `abstract` | Lebih deskriptif |

### 6. Kata Kunci untuk Exception Handling

| Versi Lama | Versi Baru | Java | Alasan Perbaikan |
|------------|------------|------|------------------|
| `tangkep` | `cokot` | `catch` | Lebih natural Sunda |
| `lempar` | `buang` | `throw` | Lebih natural untuk "membuang" exception |

## Contoh Penggunaan Kata Kunci yang Diperbaiki

### 1. Program Hello World dengan Kata Kunci Baru

```sunda
paket contoh.hello;

umum kelas Hello {
    umum statis void utama(teks[] args) {
        System.out.println("Wilujeng Sumping ka SundaLang!");
        
        wilangan umur = 25;
        leres_lepat dewasa = leres;
        
        upami (dewasa) {
            System.out.println("Geus dewasa");
        } tapi {
            System.out.println("Can budak");
        }
    }
}
```

### 2. Contoh dengan Tipe Data Baru

```sunda
umum kelas ContohTipeData {
    umum statis void utama(teks[] args) {
        // Tipe data yang diperbaiki
        wilangan angka = 42;
        wilangan_panjang angka_gede = 1234567890L;
        desimal harga = 15.5f;
        desimal_gede pi = 3.14159265359;
        leres_lepat aktif = leres;
        
        upami (aktif jeung angka > 0) {
            System.out.println("Angka positif jeung aktif");
        } lamun (henteu aktif atawa angka <= 0) {
            System.out.println("Teu aktif atawa angka negatif");
        }
    }
}
```

### 3. Contoh Loop dengan Kata Kunci Baru

```sunda
umum kelas ContohLoop {
    umum statis void utama(teks[] args) {
        // While loop
        wilangan i = 0;
        bari (i < 5) {
            upami (i == 2) {
                tuluykeun;  // skip angka 2
            }
            System.out.println("Angka: " + i);
            i++;
        }
        
        // Do-while loop
        wilangan j = 0;
        pigawe {
            System.out.println("J: " + j);
            j++;
        } bari (j < 3);
    }
}
```

### 4. Contoh Exception Handling

```sunda
umum kelas ContohException {
    umum statis wilangan bagi(wilangan a, wilangan b) {
        upami (b == 0) {
            buang anyar ArithmeticException("Teu bisa dibagi ku nol!");
        }
        balikkeun a / b;
    }
    
    umum statis void utama(teks[] args) {
        coba {
            wilangan hasil = bagi(10, 0);
            System.out.println("Hasil: " + hasil);
        } cokot (ArithmeticException e) {
            System.out.println("Kasalahan: " + e.getMessage());
        } ahirna {
            System.out.println("Réngsé");
        }
    }
}
```

### 5. Contoh OOP dengan Inheritance

```sunda
// Kelas abstrak
teu_lengkep kelas Sato {
    dijaga teks ngaran;
    
    umum Sato(teks ngaran) {
        ieu.ngaran = ngaran;
    }
    
    teu_lengkep void sora();
}

// Interface
antarmuka Lumpat {
    void lumpat();
}

// Kelas turunan
umum kelas Anjing turun_ti Sato ngalaksanakeun Lumpat {
    umum Anjing(teks ngaran) {
        indung(ngaran);
    }
    
    umum void sora() {
        System.out.println(ngaran + " ngaguk: Guk guk!");
    }
    
    umum void lumpat() {
        System.out.println(ngaran + " keur lumpat gancang");
    }
}
```

### 6. Contoh Switch Statement

```sunda
umum kelas ContohPilih {
    umum statis void utama(teks[] args) {
        wilangan poé = 3;
        
        pilih (poé) {
            kasus 1:
                System.out.println("Senén");
                stop;
            kasus 2:
                System.out.println("Salasa");
                stop;
            kasus 3:
                System.out.println("Rebo");
                stop;
            standar:
                System.out.println("Poé séjén");
        }
    }
}
```

## Implementasi dalam Transpiler

Untuk mengimplementasikan perbaikan ini, perlu update pada file `sundalang_transpiler.py`:

```python
# Mapping kata kunci yang diperbaiki
KEYWORD_MAPPING = {
    # Kata kunci utama
    'paket': 'package',
    'lebetkeun': 'import',
    'kelas': 'class',
    'antarmuka': 'interface',
    
    # Access modifiers
    'umum': 'public',
    'pribadi': 'private',
    'dijaga': 'protected',
    'statis': 'static',
    'tetep': 'final',
    'teu_lengkep': 'abstract',
    
    # Control flow
    'mun': 'if',
    'upami': 'if',
    'lamun': 'if',
    'sanes': 'else',
    'tapi': 'else',
    'pikeun': 'for',
    'bari': 'while',
    'pigawe': 'do',
    'pilih': 'switch',
    'kasus': 'case',
    'standar': 'default',
    'stop': 'break',
    'tuluykeun': 'continue',
    
    # Keywords
    'anyar': 'new',
    'ieu': 'this',
    'indung': 'super',
    'balikkeun': 'return',
    'leres': 'true',
    'lepat': 'false',
    'kosong': 'null',
    
    # OOP
    'turun_ti': 'extends',
    'ngalaksanakeun': 'implements',
    
    # Exception handling
    'coba': 'try',
    'cokot': 'catch',
    'ahirna': 'finally',
    'buang': 'throw',
    
    # Logical operators (akan dihandle khusus)
    'jeung': '&&',
    'atawa': '||',
    'henteu': '!',
}

# Mapping tipe data yang diperbaiki
TYPE_MAPPING = {
    'wilangan': 'int',
    'wilangan_panjang': 'long',
    'desimal': 'float',
    'desimal_gede': 'double',
    'huruf': 'char',
    'teks': 'String',
    'leres_lepat': 'boolean',
    'void': 'void',
}
```

## Catatan Implementasi

1. **Backward Compatibility**: Kata kunci lama masih didukung untuk kompatibilitas
2. **Operator Logika**: `jeung`, `atawa`, `henteu` perlu penanganan khusus dalam parser
3. **Method Names**: Nama method seperti `utama` untuk `main` juga bisa dipertimbangkan
4. **Comments**: Mendukung komentar dalam bahasa Sunda

## Rekomendasi Selanjutnya

1. **Survey Komunitas**: Lakukan survey ke komunitas Sunda untuk validasi kata kunci
2. **Dokumentasi**: Buat dokumentasi lengkap dengan contoh-contoh
3. **Testing**: Buat test suite yang komprehensif
4. **IDE Support**: Develop syntax highlighting untuk editor populer
5. **Standard Library**: Buat standard library dengan nama fungsi berbahasa Sunda

---

**Catatan**: Perbaikan ini bertujuan membuat SundaLang lebih natural bagi penutur bahasa Sunda sambil tetap mempertahankan kemudahan pembelajaran bagi programmer yang sudah familiar dengan Java.