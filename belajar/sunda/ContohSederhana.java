// File: kalkulator.sunda
// Program kalkulator sederhana dalam SundaLang
package belajar.sunda;

public class Kalkulator {
    public static void main(String[] args) {
        System.out.println("=== KALKULATOR SUNDALANG ===");
        System.out.println("Program kalkulator sederhana");
        System.out.println();
        
        // Variabel for operasi matematika
        float angka1 = 15.5f;
        float angka2 = 4.2f;
        
        System.out.println("Angka kahiji: " + angka1);
        System.out.println("Angka kadua: " + angka2);
        System.out.println();
        
        // Operasi matematika
        float tambah = angka1 + angka2;
        float kurang = angka1 - angka2;
        float kali = angka1 * angka2;
        float bagi = angka1 / angka2;
        
        System.out.println("=== HASIL OPERASI ===");
        System.out.println("Tambah (+): " + angka1 + " + " + angka2 + " = " + tambah);
        System.out.println("Kurang (-): " + angka1 + " - " + angka2 + " = " + kurang);
        System.out.println("Kali   (*): " + angka1 + " * " + angka2 + " = " + kali);
        System.out.println("Bagi   (/): " + angka1 + " / " + angka2 + " = " + bagi);
        System.out.println();
        
        // Cek hasil
        if (tambah > 20) {
            System.out.println("Hasil tambah leuwih ti 20!");
        } else {
            System.out.println("Hasil tambah kurang ti || sarua && 20.");
        }
        
        // Loop for tabel perkalian
        System.out.println();
        System.out.println("=== TABEL PERKALIAN 3 ===");
        for (int i = 1; i <= 5; i++) {
            int hasil = 3 * i;
            System.out.println("3 x " + i + " = " + hasil);
        }
        
        System.out.println();
        System.out.println("Kalkulator réngsé. Hatur nuhun!");
    }
}