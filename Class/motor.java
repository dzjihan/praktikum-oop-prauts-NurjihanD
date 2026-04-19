package Class;
public class motor {
    // Atribut
    private String warna;
    private String merk;

    // Constructor
    public motor(String warna, String merk) {
        this.warna = warna;
        this.merk = merk;
    }

    // Metode
    public void tampilkanInfo() {
        System.out.println("Warna: " + warna);
        System.out.println("Merk: " + merk);
    }

    // Tambahan: Method main untuk menjalankan kodenya
    public static void main(String[] args) {
        motor motorBaru = new motor("Hitam", "Honda");
        motorBaru.tampilkanInfo();
    }
}