package tugas_praktikum_10_final;

class Produk {
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getJudul() {
        return judul;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public String getPenulis() {
        return penulis;
    }

    public String getInfoProduk() {
        return "Judul   : " + judul + "\nPenulis : " + penulis;
    }
}

class Komik extends Produk {
    private int jumlahHalaman;

    public Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Judul   : " + judul
                + "\nPenulis : " + penulis
                + "\nJumlah Halaman : " + jumlahHalaman;
    }
}

class Games extends Produk {
    private int waktuMain;

    public Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "Judul   : " + judul
                + "\nPenulis : " + penulis
                + "\nWaktu Main : " + waktuMain + " jam";
    }
}

public class Soal5 {
    public static void main(String[] args) {
        Komik komik = new Komik(200, "Naruto", "Masashi Kishimoto");
        Games games = new Games(50, "Minecraft", "Markus Persson");

        // contoh pemakaian setter dan getter
        komik.setJudul("One Piece");
        komik.setPenulis("Eiichiro Oda");
        System.out.println("Judul komik diubah menjadi: " + komik.getJudul());
        System.out.println("Penulisnya: " + komik.getPenulis());
        System.out.println();

        System.out.println("=== Komik ===");
        System.out.println(komik.getInfoProduk());
        System.out.println();
        System.out.println("=== Games ===");
        System.out.println(games.getInfoProduk());
    }
}
