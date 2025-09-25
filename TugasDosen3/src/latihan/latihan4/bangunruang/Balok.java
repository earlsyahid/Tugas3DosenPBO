package latihan.latihan4.bangunruang;
import latihan.latihan4.bangundatar.PersegiPanjang;

// Class Balok (Bangun Ruang)
public class Balok extends PersegiPanjang {
    public double tinggi; // atribut tinggi balok
    // Constructor  
    public Balok(double panjang, double lebar, double tinggi) {
        super(panjang, lebar); // memanggil constructor PersegiPanjang
        this.tinggi = tinggi;
    }

    // Hitung volume
    // luas alas = panjang × lebar (dari class PersegiPanjang)
    public double volume() {
        return luas() * tinggi; // luas alas * tinggi
    }

    // Hitung luas permukaan
    // Formula: 2 × (pl + pt + lt) = 2 × (panjang*lebar + panjang*tinggi + lebar*tinggi)
    public double luasPermukaan() {
        return 2 * ((panjang * lebar) + (panjang * tinggi) + (lebar * tinggi));
    }
}