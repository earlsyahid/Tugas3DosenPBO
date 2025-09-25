package latihan.latihan4.main;

import latihan.latihan4.bangundatar.*;
import latihan.latihan4.bangunruang.*;

// Class utama untuk menguji Bangun Datar dan Bangun Ruang
public class Bangun {
    public static void main(String[] args) {
        // Buat objek Bangun Datar
        PersegiPanjang pp = new PersegiPanjang(6, 10);
        Segitiga sg = new Segitiga(4, 5, 3, 4, 5);
        Lingkaran l = new Lingkaran(9);
        Persegi p = new Persegi(6);

        // Buat objek Bangun Ruang
        Balok b = new Balok(6, 8, 4);
        Kubus k = new Kubus(6);
        Tabung t = new Tabung(9, 12);
        Prisma pr = new Prisma(4, 5, 3, 4, 5, 8);

        //Output hasil perhitungan
        System.out.println("========== Bangun Datar ==========");
        System.out.println("Persegi Panjang luas : " + pp.luas() + ",   keliling   : " + pp.keliling());
        System.out.println("Segitiga luas        : " + sg.luas() + ",   keliling   : " + sg.keliling());
        System.out.println("Lingkaran luas       : " + l.luas() + ", keliling   : " + l.keliling());
        System.out.println("Persegi luas         : " + p.luas() + ",   keliling   : " + p.keliling());

        System.out.println("\n========== Bangun Ruang ==========");
        System.out.println("Balok volume         : " + b.volume() + ",               luas permukaan   : " + b.luasPermukaan());
        System.out.println("Kubus volume         : " + k.volume() + ",               luas permukaan   : " + k.luasPermukaan());
        System.out.println("Tabung volume        : " + t.volume() + ",             luas permukaan   : " + t.luasPermukaan());
        System.out.println("Prisma volume        : " + pr.volume() + ",                luas permukaan   : " + pr.luasPermukaan());
    }
}