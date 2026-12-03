class Transaksi {
    private double hargaBarang;
    private int jumlahBarang;
    private double diskon;

    Transaksi(double hargaBarang) {
        this(hargaBarang, 1, 0);
    }

    Transaksi(double hargaBarang, int jumlahBarang) {
        this(hargaBarang, jumlahBarang, 0);
    }

    Transaksi(double hargaBarang, int jumlahBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
    }

    double totalHarga() {
        double subtotal = hargaBarang * jumlahBarang;
        return subtotal - (subtotal * diskon / 100);
    }

    void cetak() {
        System.out.println("Harga barang  : Rp " + hargaBarang);
        System.out.println("Jumlah barang : " + jumlahBarang);
        System.out.println("Diskon        : " + diskon + "%");
        System.out.println("Total bayar   : Rp " + totalHarga());
        System.out.println("-----------------------------");
    }
}

public class Kasir {
    public static void main(String[] args) {
        System.out.println("== Hanya harga barang ==");
        Transaksi t1 = new Transaksi(15000);
        t1.cetak();

        System.out.println("== Harga dan jumlah barang ==");
        Transaksi t2 = new Transaksi(15000, 4);
        t2.cetak();

        System.out.println("== Data lengkap (harga, jumlah, diskon) ==");
        Transaksi t3 = new Transaksi(15000, 4, 10);
        t3.cetak();
    }
}
