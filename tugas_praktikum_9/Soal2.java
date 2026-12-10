package tugas_praktikum_9;

public class Soal2 {

    static class BangunDatar {
        protected double alas;
        protected double tinggi;
    }

    static class Segitiga extends BangunDatar {
        Segitiga(double alas, double tinggi) {
            this.alas = alas;
            this.tinggi = tinggi;
        }

        double luas() {
            return 0.5 * alas * tinggi;
        }
    }

    public static void main(String[] args) {
        Segitiga s = new Segitiga(10, 5);
        System.out.println("Luas segitiga: " + s.luas());
    }
}
