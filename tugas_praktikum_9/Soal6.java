package tugas_praktikum_9;

public class Soal6 {

    static class Produk {
        String judul;
        String penulis;

        Produk(String judul, String penulis) {
            this.judul = judul;
            this.penulis = penulis;
        }
    }

    static class Komik extends Produk {
        int jumlahHalaman;

        Komik(int jumlahHalaman, String judul, String penulis) {
            super(judul, penulis);
            this.jumlahHalaman = jumlahHalaman;
        }

        void getInfoProduk() {
            System.out.println("Komik: " + judul + ", Penulis: " + penulis
                    + ", Jumlah halaman: " + jumlahHalaman);
        }
    }

    static class Games extends Produk {
        int waktuMain;

        Games(int waktuMain, String judul, String penulis) {
            super(judul, penulis);
            this.waktuMain = waktuMain;
        }

        void getInfoProduk() {
            System.out.println("Games: " + judul + ", Penulis: " + penulis
                    + ", Waktu main: " + waktuMain + " jam");
        }
    }

    public static void main(String[] args) {
        Komik komik = new Komik(100, "Naruto", "Masashi Kishimoto");
        Games games = new Games(50, "Uncharted", "Neil Druckmann");
        
        komik.getInfoProduk();
        games.getInfoProduk();
    }
}
