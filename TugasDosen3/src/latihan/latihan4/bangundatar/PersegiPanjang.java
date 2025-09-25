package latihan.latihan4.bangundatar;

// Class Persegi Panjang (Bangun Datar)
public class PersegiPanjang {
    public double panjang;
    public double lebar;

    // Constructor
    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    // Hitung luas
    // Formula: luas = panjang × lebar
    public double luas() {
        return panjang * lebar;
    }

    // Hitung keliling
    // Formula: keliling = 2 × (panjang + lebar)
    public double keliling() {
        return 2 * (panjang + lebar);
    }
}