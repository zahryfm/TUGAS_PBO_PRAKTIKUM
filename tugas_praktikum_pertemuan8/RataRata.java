class Nilai {
    private double[] data;

    Nilai(double... data) {
        this.data = data;
    }

    Hasil hitungRataRata() {
        double total = 0;
        for (double d : data) {
            total += d;
        }
        return new Hasil(total, data.length);
    }
}

class Hasil {
    private double total;
    private int banyak;

    Hasil(double total, int banyak) {
        this.total = total;
        this.banyak = banyak;
    }

    double getRataRata() {
        return total / banyak;
    }

    void tampil() {
        System.out.println("Jumlah data : " + banyak);
        System.out.println("Total nilai : " + total);
        System.out.println("Rata-rata   : " + getRataRata());
    }
}

public class RataRata {
    public static void main(String[] args) {
        Nilai n = new Nilai(80, 75, 90, 85, 70);
        Hasil h = n.hitungRataRata();
        h.tampil();
    }
}
