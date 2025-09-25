package latihan.latihan4.bangundatar;

// Class Segitiga (Bangun Datar)
public class Segitiga {
    public double alas;
    public double tinggi;
    public double sisi1, sisi2, sisi3;

    // Constructor
    public Segitiga(double alas, double tinggi, double sisi1, double sisi2, double sisi3) {
        this.alas = alas; // atribut alas segitiga
        this.tinggi = tinggi; // atribut tinggi segitiga
        this.sisi1 = sisi1; // atribut sisi1 segitiga
        this.sisi2 = sisi2; // atribut sisi2 segitiga
        this.sisi3 = sisi3; // atribut sisi3 segitiga
    }

    // Hitung luas
    // Formula: luas = 0.5 × alas × tinggi
    public double luas() {
        return 0.5 * alas * tinggi;
    }

    // Hitung keliling
    // Formula: keliling = sisi1 + sisi2 + sisi3
    public double keliling() {
        return sisi1 + sisi2 + sisi3;
    }
}