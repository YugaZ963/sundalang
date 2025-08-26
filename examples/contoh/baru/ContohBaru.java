// Contoh program SundaLang dengan kata kunci yang diperbaiki
package contoh.baru;

import java.util.ArrayList;
import java.util.Scanner;

public class ContohBaru {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=== Wilujeng Sumping ka SundaLang Anyar ===");
        System.out.println("Program this ngagunakeun kata kunci anu geus diperbaiki");
        
        // Variabel dengan tipe data new
        int umur = 25;
        String ngaran = "Asep Surasep";
        float tinggi = 170.5f;
        boolean aktif = true;
        
        // Tampilkeun informasi
        tampilkeunInfo(ngaran, umur, tinggi, aktif);
        
        // Coba kontrol alur
        cobaKontrolAlur();
        
        // Coba exception handling
        cobaExceptionHandling();
        
        System.out.println("\nProgram réngsé. Hatur nuhun!");
    }
    
    private static void tampilkeunInfo(String ngaran, int umur, float tinggi, boolean aktif) {
        System.out.println("\n=== Informasi Jalmi ===");
        System.out.println("Ngaran: " + ngaran);
        System.out.println("Umur: " + umur + " taun");
        System.out.println("Tinggi: " + tinggi + " cm");
        
        // Gunakeun kata kunci new for kondisi
        if (aktif && umur >= 17) {
            System.out.println("Status: Dewasa && aktif");
        } if (! aktif) {
            System.out.println("Status: Teu aktif");
        } else {
            System.out.println("Status: Can budak");
        }
    }
    
    private static void cobaKontrolAlur() {
        System.out.println("\n=== Coba Kontrol Alur ===");
        
        // For loop
        System.out.println("Hitung ti 1 nepi ka 5:");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                System.out.println("Skip angka " + i);
                continue;
            }
            System.out.println("Angka: " + i);
        }
        
        // While loop dengan kata kunci new
        System.out.println("\nHitung mundur:");
        int j = 3;
        while (j > 0) {
            System.out.println(j);
            j--;
        }
        
        // Switch dengan kata kunci new
        int poé = 2;
        System.out.println("\nPoé ka-" + poé + " nyaéta:");
        switch (poé) {
            case 1:
                System.out.println("Senén");
                break;
            case 2:
                System.out.println("Salasa");
                break;
            case 3:
                System.out.println("Rebo");
                break;
            default:
                System.out.println("Poé séjén");
        }
    }
    
    private static void cobaExceptionHandling() {
        System.out.println("\n=== Coba Exception Handling ===");
        
        try {
            int hasil = bagiAngka(10, 0);
            System.out.println("Hasil: " + hasil);
        } catch (ArithmeticException e) {
            System.out.println("Kasalahan: " + e.getMessage());
        } finally {
            System.out.println("Blok finally dieksekusi");
        }
    }
    
    private static int bagiAngka(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Teu bisa dibagi ku nol!");
        }
        return a / b;
    }
}

// Kelas pikeun nunjukkeun OOP
class Jalmi {
    protected String ngaran;
    protected int umur;
    private boolean aktif;
    
    public Jalmi(String ngaran, int umur) {
        this.ngaran = ngaran;
        this.umur = umur;
        this.aktif = true;
    }
    
    public String getNgaran() {
        return this.ngaran;
    }
    
    public void setNgaran(String ngaran) {
        if (ngaran != null && !ngaran.isEmpty()) {
            this.ngaran = ngaran;
        } else {
            System.out.println("Ngaran teu tiasa null!");
        }
    }
    
    public boolean dewasa() {
        return this.umur >= 17;
    }
    
    public String toString() {
        return "Jalmi{ngaran='" + ngaran + "', umur=" + umur + ", aktif=" + aktif + "}";
    }
}

// Kelas turunan
class Murid extends Jalmi {
    private String sakola;
    private int tingkat;
    
    public Murid(String ngaran, int umur, String sakola, int tingkat) {
        super(ngaran, umur);
        this.sakola = sakola;
        this.tingkat = tingkat;
    }
    
    public String getSakola() {
        return this.sakola;
    }
    
    public int getTingkat() {
        return this.tingkat;
    }
    
    public String toString() {
        return "Murid{ngaran='" + ngaran + "', umur=" + umur + 
               ", sakola='" + sakola + "', tingkat=" + tingkat + "}";
    }
}