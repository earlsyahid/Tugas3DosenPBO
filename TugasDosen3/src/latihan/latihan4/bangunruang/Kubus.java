package latihan.latihan4.bangunruang;
import latihan.latihan4.bangundatar.Persegi;

// Class Kubus (Bangun Ruang)
public class Kubus extends Persegi {
    // Constructor
    public Kubus(double sisi) {
        super(sisi);// memanggil constructor class Persegi
    }

    // Hitung volume
    // Formula: volume = sisi × sisi × sisi
    public double volume() {
        return sisi * sisi * sisi;
    }

    // Hitung luas permukaan
    // Formula: luasPermukaan = 6 × sisi × sisi
    public double luasPermukaan() {
        return 6 * sisi * sisi;
    }
}