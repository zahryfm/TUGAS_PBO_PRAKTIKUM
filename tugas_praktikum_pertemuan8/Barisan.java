class Deret {
    void isiBarisan(int[] barisan, int suku1, int rasio) {
        barisan[0] = suku1;
        for (int i = 1; i < barisan.length; i++) {
            barisan[i] = barisan[i - 1] * rasio;
        }
    }

    void tampil(int[] barisan) {
        System.out.print("{");
        for (int i = 0; i < barisan.length; i++) {
            System.out.print(barisan[i]);
            if (i < barisan.length - 1) System.out.print(", ");
        }
        System.out.println("}");
    }
}

public class Barisan {
    public static void main(String[] args) {
        int[] angka = new int[5];
        Deret d = new Deret();

        System.out.print("Sebelum diisi : ");
        d.tampil(angka);

        d.isiBarisan(angka, 6, 2);

        System.out.print("Sesudah diisi : ");
        d.tampil(angka);
    }
}
