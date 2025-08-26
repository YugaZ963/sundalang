package belajar.sunda;

// Program latihan OOP (Object-Oriented Programming)
// Mencakup: class, object, inheritance, encapsulation

// Class dasar: Kendaraan
class Kendaraan {
    protected String merk;
    protected String model;
    protected int tahun;
    protected float kecepatan;
    
    // Constructor
    public Kendaraan(String merk, String model, int tahun) {
        this.merk = merk;
        this.model = model;
        this.tahun = tahun;
        this.kecepatan = 0.0f;
    }
    
    // Method untuk menampilkan info
    public void tampilkanInfo() {
        System.out.println("Merk: " + merk);
        System.out.println("Model: " + model);
        System.out.println("Tahun: " + tahun);
        System.out.println("Kecepatan: " + kecepatan + " km/jam");
    }
    
    // Method untuk menyalakan mesin
    public void nyalakanMesin() {
        System.out.println(merk + " " + model + " mesin dinyalakan!");
    }
    
    // Method untuk mempercepat
    public void percepat(float tambahan) {
        kecepatan += tambahan;
        System.out.println("Kecepatan bertambah jadi " + kecepatan + " km/jam");
    }
    
    // Method untuk mengerem
    public void rem(float pengurangan) {
        kecepatan -= pengurangan;
        if (kecepatan < 0) {
            kecepatan = 0;
        }
        System.out.println("Kecepatan berkurang jadi " + kecepatan + " km/jam");
    }
}

// Class extends: Mobil
class Mobil extends Kendaraan {
    private int jumlahPintu;
    private String jenisBahanBakar;
    
    // Constructor
    public Mobil(String merk, String model, int tahun, int jumlahPintu, String jenisBahanBakar) {
        super(merk, model, tahun);  // Panggil constructor parent
        this.jumlahPintu = jumlahPintu;
        this.jenisBahanBakar = jenisBahanBakar;
    }
    
    // Override method tampilkanInfo
    @Override
    public void tampilkanInfo() {
        System.out.println("=== INFO MOBIL ===");
        super.tampilkanInfo();  // Panggil method parent
        System.out.println("Jumlah Pintu: " + jumlahPintu);
        System.out.println("Bahan Bakar: " + jenisBahanBakar);
    }
    
    // Method khusus mobil
    public void klakson() {
        System.out.println("Tin tin! Klakson mobil berbunyi!");
    }
    
    public void nyalakanAC() {
        System.out.println("AC mobil dinyalakan. Sejuk!");
    }
}

// Class extends: Motor
class Motor extends Kendaraan {
    private int kapasitasMesin;
    private boolean adaGigi;
    
    // Constructor
    public Motor(String merk, String model, int tahun, int kapasitasMesin, boolean adaGigi) {
        super(merk, model, tahun);
        this.kapasitasMesin = kapasitasMesin;
        this.adaGigi = adaGigi;
    }
    
    // Override method tampilkanInfo
    @Override
    public void tampilkanInfo() {
        System.out.println("=== INFO MOTOR ===");
        super.tampilkanInfo();
        System.out.println("Kapasitas Mesin: " + kapasitasMesin + " cc");
        System.out.println("Ada Gigi: " + (adaGigi ? "Ya" : "Tidak (Matic)"));
    }
    
    // Method khusus motor
    public void klakson() {
        System.out.println("Beep beep! Klakson motor berbunyi!");
    }
    
    public void wheelie() {
        if (kecepatan > 30) {
            System.out.println("Wheelie! Motor berdiri dengan roda belakang!");
        } else {
            System.out.println("Kecepatan kurang untuk wheelie. Minimal 30 km/jam.");
        }
    }
}

// Class untuk mengelola kendaraan
class GarageManager {
    private Kendaraan[] daftarKendaraan;
    private int jumlahKendaraan;
    
    public GarageManager(int kapasitas) {
        daftarKendaraan = new Kendaraan[kapasitas];
        jumlahKendaraan = 0;
    }
    
    public void tambahKendaraan(Kendaraan kendaraan) {
        if (jumlahKendaraan < daftarKendaraan.length) {
            daftarKendaraan[jumlahKendaraan] = kendaraan;
            jumlahKendaraan++;
            System.out.println("Kendaraan berhasil ditambahkan ke garage!");
        } else {
            System.out.println("Garage penuh! Tidak bisa menambah kendaraan.");
        }
    }
    
    public void tampilkanSemuaKendaraan() {
        System.out.println("\n=== DAFTAR KENDARAAN DI GARAGE ===");
        if (jumlahKendaraan == 0) {
            System.out.println("Garage null.");
        } else {
            for (int i = 0; i < jumlahKendaraan; i++) {
                System.out.println("\nKendaraan " + (i + 1) + ":");
                daftarKendaraan[i].tampilkanInfo();
            }
        }
    }
}

// Class main
public class LatihanOop {
    public static void main(String[] args) {
        System.out.println("=== LATIHAN OOP SUNDALANG ===");
        System.out.println("Simulasi Garage Kendaraan\n");
        
        // Buat objek kendaraan
        Mobil mobil1 = new Mobil("Toyota", "Avanza", 2020, 4, "Bensin");
        Mobil mobil2 = new Mobil("Honda", "Civic", 2019, 4, "Bensin");
        Motor motor1 = new Motor("Yamaha", "NMAX", 2021, 155, false);
        Motor motor2 = new Motor("Honda", "CBR150R", 2020, 150, true);
        
        // Buat garage manager
        GarageManager garage = new GarageManager(10);
        
        // Tambahkan kendaraan ke garage
        garage.tambahKendaraan(mobil1);
        garage.tambahKendaraan(mobil2);
        garage.tambahKendaraan(motor1);
        garage.tambahKendaraan(motor2);
        
        // Tampilkan semua kendaraan
        garage.tampilkanSemuaKendaraan();
        
        // Demo penggunaan kendaraan
        System.out.println("\n=== DEMO PENGGUNAAN KENDARAAN ===");
        
        // Demo mobil
        System.out.println("\n--- Demo Mobil Toyota Avanza ---");
        mobil1.nyalakanMesin();
        mobil1.percepat(50.0f);
        mobil1.klakson();
        mobil1.nyalakanAC();
        mobil1.rem(20.0f);
        
        // Demo motor
        System.out.println("\n--- Demo Motor Yamaha NMAX ---");
        motor1.nyalakanMesin();
        motor1.percepat(40.0f);
        motor1.klakson();
        motor1.wheelie();
        motor1.rem(50.0f);
        
        // Demo motor sport
        System.out.println("\n--- Demo Motor Honda CBR150R ---");
        motor2.nyalakanMesin();
        motor2.percepat(60.0f);
        motor2.wheelie();
        motor2.rem(30.0f);
        
        System.out.println("\n=== DEMO SELESAI ===");
    }
}