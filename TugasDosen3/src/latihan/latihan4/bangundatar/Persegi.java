package latihan.latihan4.bangundatar;

// Class Persegi (Bangun Datar)
public class Persegi {
    public double sisi; // atribut panjang sisi persegi

    // Constructor
    public Persegi(double sisi) {
        this.sisi = sisi;
    }

    // Hitung luas
    // Formula: luas = sisi × sisi
    public double luas() {
        return sisi * sisi;
    }

    // Hitung keliling
    // Formula: keliling = 4 × sisi
    public double keliling() {
        return 4 * sisi;
    }
}