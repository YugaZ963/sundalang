package belajar.sunda;

// Program latihan dasar SundaLang
// Mencakup: variabel, operator, kondisi, loop

public class LatihanDasar {
    public static void main(String[] args) {
        System.out.println("=== LATIHAN DASAR SUNDALANG ===");
        System.out.println();
        
        // 1. Variabel dan tipe data
        System.out.println("1. VARIABEL DAN TIPE DATA");
        String ngaran = "Budi Santoso";
        int umur = 20;
        float tinggi = 175.5f;
        boolean mahasiswa = true;
        
        System.out.println("Ngaran: " + ngaran);
        System.out.println("Umur: " + umur + " taun");
        System.out.println("Tinggi: " + tinggi + " cm");
        System.out.println("Mahasiswa: " + mahasiswa);
        System.out.println();
        
        // 2. Operator aritmatika
        System.out.println("2. OPERATOR ARITMATIKA");
        int a = 15;
        int b = 4;
        
        System.out.println(a + " + " + b + " = " + (a + b));
        System.out.println(a + " - " + b + " = " + (a - b));
        System.out.println(a + " * " + b + " = " + (a * b));
        System.out.println(a + " / " + b + " = " + (a / b));
        System.out.println(a + " % " + b + " = " + (a % b));
        System.out.println();
        
        // 3. Kondisi IF-ELSE
        System.out.println("3. KONDISI IF-ELSE");
        int nilai = 85;
        
        if (nilai >= 90) {
            System.out.println("Grade A - Alus pisan!");
        } else if (nilai >= 80) {
            System.out.println("Grade B - Alus!");
        } else if (nilai >= 70) {
            System.out.println("Grade C - Cukup");
        } else {
            System.out.println("Grade D - Kudu diajar deui");
        }
        System.out.println();
        
        // 4. Loop FOR
        System.out.println("4. LOOP FOR - Hitung 1 s/d 5");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Hitungan: " + i);
        }
        System.out.println();
        
        // 5. Loop WHILE
        System.out.println("5. LOOP WHILE - Countdown");
        int countdown = 5;
        while (countdown > 0) {
            System.out.println("Countdown: " + countdown);
            countdown--;
        }
        System.out.println("Selesai!");
        System.out.println();
        
        // 6. Array
        System.out.println("6. ARRAY");
        int[] angka = {10, 20, 30, 40, 50};
        System.out.println("Isi array:");
        for (int i = 0; i < angka.length; i++) {
            System.out.println("Index " + i + ": " + angka[i]);
        }
        System.out.println();
        
        // 7. Method sederhana
        System.out.println("7. METHOD");
        int hasil = tambah(10, 5);
        System.out.println("10 + 5 = " + hasil);
        
        salam("Sunda");
    }
    
    // Method untuk menambah dua angka
    public static int tambah(int x, int y) {
        return x + y;
    }
    
    // Method untuk salam
    public static void salam(String bahasa) {
        System.out.println("Wilujeng sumping ka bahasa " + bahasa + "!");
    }
}