package Object;
public class motor2beraksi {
    public static void main(String[] args) {
        // Membuat objek baru dari class Motor2
        motor2 motor = new motor2("Hitam", "Yamaha");
        
        // Menampilkan info pertama
        motor.tampilkanInfo();
        
        // Mengubah warna dan merk menggunakan metode set (Setter)
        motor.setWarna("Biru");
        motor.setMerk("Suzuki");
        
        // Menampilkan info setelah diubah
        motor.tampilkanInfo();
    }
}