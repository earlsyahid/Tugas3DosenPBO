package latihan.latihan1;
public class MatematikaCanggihBeraksi {
    public static void main(String[] args) {
        MatematikaCanggih mtk = new MatematikaCanggih();

        System.out.println("Pertambahan  : " + mtk.pertambahan(20, 10));
        System.out.println("Pengurangan  : " + mtk.pengurangan(20, 12));
        System.out.println("Perkalian    : " + mtk.perkalian(20, 3));
        System.out.println("Pembagian    : " + mtk.pembagian(20, 2));
        System.out.println("Modulus      : " + mtk.modulus(20, 6));
    }
}