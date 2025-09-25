package latihan.latihan3;

public class MatematikaBeraksi{
    public static void main(String[] args) {
        MatematikaCanggih m = new MatematikaCanggih("2410631170170", "Syahid Ahmad Yasin");
        m.info();

        System.out.println("Pertambahan : " + m.pertambahan(12.5, 28.7, 14.2));
        System.out.println("Pertambahan : " + m.pertambahan(12.6, 28, 14));

        System.out.println("Pertambahan : " + m.pertambahan(23, 34.5));

        System.out.println("Pengurangan : " + m.pengurangan(30.5, 12.2));

        System.out.println("Perkalian   : " + m.perkalian(3.4, 9));
        System.out.println("Modulus     : " + m.modulus(20, 3));
    }
}
