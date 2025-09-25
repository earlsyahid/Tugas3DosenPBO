package latihan.latihan4.bangunruang;
import latihan.latihan4.bangundatar.Segitiga;

// Class Prisma Segitiga (Bangun Ruang)
public class Prisma extends Segitiga {
    public double tinggi; // tinggi prisma
    // Constructor
    public Prisma(double alas, double tinggiSegitiga, double sisi1, double sisi2, double sisi3, double tinggi) {
        super(alas, tinggiSegitiga, sisi1, sisi2, sisi3); // memanggil constructor Segitiga
        this.tinggi = tinggi;
    }

    // Hitung volume
    // Formula: volume = luas alas × tinggi prisma
    public double volume() {
        return luas() * tinggi; // luas() dari class Segitiga
    }

    // Hitung luas permukaan
    // Formula: luasPermukaan = 2 × luas alas + keliling alas × tinggi prisma
    public double luasPermukaan() {
        return (2 * luas()) + (keliling() * tinggi); // luas() & keliling() dari Segitiga
    }
}