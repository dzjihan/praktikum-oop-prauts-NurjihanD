package Class;
public class motorberaksi {
    public static void main(String[] args) {
        // Membuat objek baru dari class Motor
        motor motor = new motor("Merah", "Honda");
        
        // Memanggil method untuk memunculkan tulisan di layar
        motor.tampilkanInfo();
    }
}