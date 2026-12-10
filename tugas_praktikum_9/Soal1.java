package tugas_praktikum_9;

public class Soal1 {

    static class Hewan {
        protected String kaki;
        protected String contoh;

        Hewan(String kaki, String contoh) {
            this.kaki = kaki;
            this.contoh = contoh;
        }

        void jenis() {
            System.out.println("- hewan berkaki " + kaki);
        }

        void contoh() {
            System.out.println("- hewan berkaki " + kaki + ": " + contoh + ", dll");
        }
    }

    static class KakiDua extends Hewan {
        KakiDua() {
            super("dua", "kangguru, ayam, bebek");
        }
    }

    static class KakiEnam extends Hewan {
        KakiEnam() {
            super("enam", "capung, nyamuk, kupu-kupu");
        }
    }

    static class KakiEmpat extends Hewan {
        KakiEmpat() {
            super("empat", "kucing, anjing, kuda");
        }
    }

    static class KakiDelapan extends Hewan {
        KakiDelapan() {
            super("delapan", "kepiting, belalang, laba-laba");
        }
    }

    public static void main(String[] args) {
        Hewan[] daftar = {new KakiDua(), new KakiEnam(), new KakiEmpat(), new KakiDelapan()};
        
        System.out.println("Macam-macam hewan:");
        for (Hewan h : daftar) {
            h.jenis();
        }
        
        System.out.println("Contoh hewan:");
        for (Hewan h : daftar) {
            h.contoh();
        }
    }
}
