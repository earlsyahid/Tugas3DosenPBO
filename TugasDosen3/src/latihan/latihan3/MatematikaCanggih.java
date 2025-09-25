package latihan.latihan3;

public class MatematikaCanggih extends Matematika {
    private String nim;
    private String nama;

    public MatematikaCanggih(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    public double perkalian(double a, double b) {
        return a * b;
    }

    public double pembagian(double a, double b) {
        return a / b;
    }

    public double modulus(double a, double b) {
        return a % b;
    }

    public void info() {
        System.out.println("NIM: " + nim + ", Nama: " + nama);
    }
}
