package Object;
public class motor2 {
    // Atribut
    private String warna;
    private String merk;

    // Constructor
    public motor2(String warna, String merk) {
        this.warna = warna;
        this.merk = merk;
    }

    // Metode untuk mengubah warna (Setter)
    public void setWarna(String warna) {
        this.warna = warna;
    }

    // Metode untuk mengubah merk (Setter)
    public void setMerk(String merk) {
        this.merk = merk;
    }

    // Metode untuk menampilkan info
    public void tampilkanInfo() {
        System.out.println("Warna: " + warna);
        System.out.println("Merk: " + merk);
    }
}
