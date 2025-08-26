// File: contoh_sederhana.sunda
// Contoh program SundaLang sederhana
package belajar.sunda;

public class ContohSederhana {
    public static void main(String[] args) {
        System.out.println("=== Wilujeng Sumping ka SundaLang ===");
        System.out.println("Ieu program munggaran abdi!");
        
        // Variabel dasar
        String ngaran = "Budi Santoso";
        int umur = 20;
        float tinggi = 165.5f;
        boolean mahasiswa = true;
        
        // Tampilkeun informasi
        System.out.println("\n=== Informasi Pribadi ===");
        System.out.println("Ngaran: " + ngaran);
        System.out.println("Umur: " + umur + " taun");
        System.out.println("Tinggi: " + tinggi + " cm");
        System.out.println("Mahasiswa: " + mahasiswa);
        
        // Cek umur
        if (umur >= 17) {
            System.out.println("Status: Geus dewasa");
        } else {
            System.out.println("Status: Can budak");
        }
        
        // Loop sederhana
        System.out.println("\n=== Hitung ti 1 nepi ka 5 ===");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Angka: " + i);
        }
        
        // Coba operator logika
        if (mahasiswa && umur >= 18) {
            System.out.println("\nBisa milih dina Pemilu!");
        }
        
        System.out.println("\nProgram réngsé. Hatur nuhun!");
    }
}