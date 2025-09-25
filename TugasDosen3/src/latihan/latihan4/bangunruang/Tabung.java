package latihan.latihan4.bangunruang;
import latihan.latihan4.bangundatar.Lingkaran;

// Class Tabung (Bangun Ruang)
// Rumus volume        = luas alas × tinggi = π × r² × t
// Rumus luasPermukaan = 2 × luas alas + keliling alas × tinggi
//                    = 2πr² + 2πrt
public class Tabung extends Lingkaran {
    public double tinggi;
    // Constructor
    public Tabung(double r, double tinggi) {
        super(r); // memanggil constructor Lingkaran
        this.tinggi = tinggi;
    }

    // Hitung volume
    // Formula: volume = luas alas × tinggi
    // luas() dari Lingkaran = π × r²
    public double volume() {
        return luas() * tinggi; // luas alas * tinggi
    }

    // Hitung luas permukaan
    // Formula: luasPermukaan = 2 × luas alas + keliling alas × tinggi
    // keliling() dari Lingkaran = 2 × π × r
    public double luasPermukaan() {
        return (2 * 3.14 * r * tinggi) + (2 * luas());
    }
}