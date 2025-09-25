package latihan.latihan4.bangundatar;

// Class Lingkaran (Bangun Datar)
public class Lingkaran {
    public double r;// atribut jari-jari lingkaran

    // Constructor
    public Lingkaran(double r) {
        this.r = r;
    }

    //Hitung luas
    // Formula: luas = π × r × r
    public double luas() {
        return 3.14 * r * r;
    }

    //Hitung keliling
    // Formula: keliling = 2 × π × r
    public double keliling() {
        return 2 * 3.14 * r;
    }
}