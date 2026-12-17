package tugas_praktikum_10_final;

// Soal 1: Polimorfisme

class Bentuk {
    public double luas() {
        return 0;
    }
}

class PersegiPanjang extends Bentuk {
    private double panjang, lebar;

    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    public double luas() {
        return panjang * lebar;
    }
}

class BujurSangkar extends Bentuk {
    private double sisi;

    public BujurSangkar(double sisi) {
        this.sisi = sisi;
    }

    @Override
    public double luas() {
        return sisi * sisi;
    }
}

class Segitiga extends Bentuk {
    private double alas, tinggi;

    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }
}

class Lingkaran extends Bentuk {
    private double jariJari;

    public Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    @Override
    public double luas() {
        return Math.PI * jariJari * jariJari;
    }
}

public class Soal1 {
    public static void main(String[] args) {
        Bentuk[] daftar = {
            new PersegiPanjang(10, 5),
            new BujurSangkar(4),
            new Segitiga(6, 8),
            new Lingkaran(7)
        };

        for (Bentuk b : daftar) {
            System.out.printf("Luas %s = %.2f%n", b.getClass().getSimpleName(), b.luas());
        }
    }
}
