package latihan.latihan2;
public class MatematikaCanggihBangetBeraksi {
    public static void main(String[] args) {
        MatematikaCanggihBanget mtk = new MatematikaCanggihBanget();

        System.out.println("Pertambahan  : " + mtk.pertambahan(20, 10));
        System.out.println("Perkalian    : " + mtk.perkalian(20, 3));
        System.out.println("Modulus      : " + mtk.modulus(20, 6));
        System.out.println("Perkalian3   : " + mtk.pertambahantiga(20, 6, 12));
    }
}
