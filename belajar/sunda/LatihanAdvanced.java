package belajar.sunda;

import java.util.List;
import java.util.ArrayList;

// Program latihan advanced SundaLang
// Mencakup: exception handling, array, collections, file operations

import java.util.*;
import java.io.*;

// Class untuk operasi matematika dengan exception handling
class KalkulatorAdvanced {
    // Method pembagian dengan exception handling
    public static float bagi(float a, float b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Error: Pembagian dengan nol tidak diperbolehkan!");
        }
        return a / b;
    }
    
    // Method akar kuadrat dengan validation
    public static double akarKuadrat(double angka) throws IllegalArgumentException {
        if (angka < 0) {
            throw new IllegalArgumentException("Error: Tidak bisa menghitung akar dari int negatif!");
        }
        return Math.sqrt(angka);
    }
    
    // Method faktorial dengan recursion dan exception
    public static long faktorial(int n) throws IllegalArgumentException {
        if (n < 0) {
            throw new IllegalArgumentException("Error: Faktorial tidak bisa dihitung untuk int negatif!");
        }
        if (n > 20) {
            throw new IllegalArgumentException("Error: Faktorial terlalu besar! Maksimal 20.");
        }
        if (n <= 1) {
            return 1;
        }
        return n * faktorial(n - 1);
    }
}

// Class untuk mengelola daftar nilai mahasiswa
class DaftarNilai {
    private List<Float> daftarNilai;
    private String namaMataKuliah;
    
    public DaftarNilai(String namaMataKuliah) {
        this.namaMataKuliah = namaMataKuliah;
        this.daftarNilai = new ArrayList<>();
    }
    
    // Tambah nilai dengan validasi
    public void tambahNilai(float nilai) throws IllegalArgumentException {
        if (nilai < 0 || nilai > 100) {
            throw new IllegalArgumentException("Error: Nilai harus antara 0-100!");
        }
        daftarNilai.add(nilai);
        System.out.println("Nilai " + nilai + " berhasil ditambahkan.");
    }
    
    // Hitung rata-rata
    public float hitungRataRata() throws IllegalStateException {
        if (daftarNilai.isEmpty()) {
            throw new IllegalStateException("Error: Belum ada nilai yang dimasukkan!");
        }
        
        float total = 0;
        for (float nilai : daftarNilai) {
            total += nilai;
        }
        return total / daftarNilai.size();
    }
    
    // Cari nilai tertinggi
    public float nilaiTertinggi() throws IllegalStateException {
        if (daftarNilai.isEmpty()) {
            throw new IllegalStateException("Error: Belum ada nilai yang dimasukkan!");
        }
        
        float max = daftarNilai.get(0);
        for (float nilai : daftarNilai) {
            if (nilai > max) {
                max = nilai;
            }
        }
        return max;
    }
    
    // Cari nilai terendah
    public float nilaiTerendah() throws IllegalStateException {
        if (daftarNilai.isEmpty()) {
            throw new IllegalStateException("Error: Belum ada nilai yang dimasukkan!");
        }
        
        float min = daftarNilai.get(0);
        for (float nilai : daftarNilai) {
            if (nilai < min) {
                min = nilai;
            }
        }
        return min;
    }
    
    // Tampilkan statistik
    public void tampilkanStatistik() {
        try {
            System.out.println("\n=== STATISTIK " + namaMataKuliah.toUpperCase() + " ===");
            System.out.println("Jumlah mahasiswa: " + daftarNilai.size());
            System.out.println("Rata-rata: " + String.format("%.2f", hitungRataRata()));
            System.out.println("Nilai tertinggi: " + nilaiTertinggi());
            System.out.println("Nilai terendah: " + nilaiTerendah());
            
            // Tampilkan semua nilai
            System.out.println("Daftar nilai: " + daftarNilai);
            
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}

// Class untuk operasi array
class OperasiArray {
    // Method untuk mencari elemen dalam array
    public static int cariElemen(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;  // Return index
            }
        }
        return -1;  // Tidak ditemukan
    }
    
    // Method untuk mengurutkan array (bubble sort)
    public static void urutkanArray(int[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    // Tukar elemen
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }
    
    // Method untuk menampilkan array
    public static void tampilkanArray(int[] array, String judul) {
        System.out.print(judul + ": [");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}

// Class main
public class LatihanAdvanced {
    public static void main(String[] args) {
        System.out.println("=== LATIHAN ADVANCED SUNDALANG ===");
        System.out.println();
        
        // 1. Exception Handling dengan Kalkulator
        System.out.println("1. EXCEPTION HANDLING - KALKULATOR");
        demoKalkulator();
        
        // 2. Collections dan Exception Handling
        System.out.println("\n2. COLLECTIONS - DAFTAR NILAI MAHASISWA");
        demoDaftarNilai();
        
        // 3. Array Operations
        System.out.println("\n3. OPERASI ARRAY");
        demoOperasiArray();
        
        // 4. Multiple Exception Handling
        System.out.println("\n4. MULTIPLE EXCEPTION HANDLING");
        demoMultipleException();
    }
    
    // Demo kalkulator dengan exception handling
    public static void demoKalkulator() {
        // Test pembagian
        try {
            float hasil1 = KalkulatorAdvanced.bagi(10.0f, 2.0f);
            System.out.println("10 / 2 = " + hasil1);
            
            float hasil2 = KalkulatorAdvanced.bagi(10.0f, 0.0f);  // Error!
            System.out.println("10 / 0 = " + hasil2);
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        
        // Test akar kuadrat
        try {
            double akar1 = KalkulatorAdvanced.akarKuadrat(16.0);
            System.out.println("√16 = " + akar1);
            
            double akar2 = KalkulatorAdvanced.akarKuadrat(-4.0);  // Error!
            System.out.println("√(-4) = " + akar2);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        
        // Test faktorial
        try {
            long fact1 = KalkulatorAdvanced.faktorial(5);
            System.out.println("5! = " + fact1);
            
            long fact2 = KalkulatorAdvanced.faktorial(-3);  // Error!
            System.out.println("(-3)! = " + fact2);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
    
    // Demo daftar nilai dengan collections
    public static void demoDaftarNilai() {
        DaftarNilai nilaiMatematika = new DaftarNilai("Matematika");
        
        // Tambah nilai dengan exception handling
        try {
            nilaiMatematika.tambahNilai(85.5f);
            nilaiMatematika.tambahNilai(92.0f);
            nilaiMatematika.tambahNilai(78.5f);
            nilaiMatematika.tambahNilai(88.0f);
            nilaiMatematika.tambahNilai(95.5f);
            
            // Coba tambah nilai invalid
            nilaiMatematika.tambahNilai(105.0f);  // Error!
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        
        // Tampilkan statistik
        nilaiMatematika.tampilkanStatistik();
    }
    
    // Demo operasi array
    public static void demoOperasiArray() {
        // Buat array
        int[] angka = {64, 34, 25, 12, 22, 11, 90, 5};
        
        // Tampilkan array asli
        OperasiArray.tampilkanArray(angka, "Array asli");
        
        // Cari elemen
        int target = 25;
        int index = OperasiArray.cariElemen(angka, target);
        if (index != -1) {
            System.out.println("Elemen " + target + " ditemukan di index " + index);
        } else {
            System.out.println("Elemen " + target + " tidak ditemukan");
        }
        
        // Urutkan array
        OperasiArray.urutkanArray(angka);
        OperasiArray.tampilkanArray(angka, "Array setelah diurutkan");
    }
    
    // Demo multiple exception handling
    public static void demoMultipleException() {
        int[] array = {1, 2, 3, 4, 5};
        String teksKosong = null;
        
        try {
            // Multiple operations yang bisa error
            System.out.println("Akses array index 10: " + array[10]);  // ArrayIndexOutOfBoundsException
            System.out.println("Panjang String null: " + teksKosong.length());  // NullPointerException
            int hasil = 10 / 0;  // ArithmeticException
            
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Error: Index di luar batas array!");
        } catch (NullPointerException e) {
            System.out.println("Null Error: Objek null tidak bisa diakses!");
        } catch (ArithmeticException e) {
            System.out.println("Math Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("General Error: " + e.getMessage());
        } finally {
            System.out.println("Blok finally: Selalu dijalankan!");
        }
    }
}