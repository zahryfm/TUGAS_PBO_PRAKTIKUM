package tugas_praktikum_9;

public class Soal3 {

    static class Kubus {
        private double sisi;

        public void setSisi(double sisi) {
            this.sisi = sisi;
        }

        public double volume() {
            return sisi * sisi * sisi;
        }
    }

    public static void main(String[] args) {
        Kubus k = new Kubus();
        k.setSisi(5);
        System.out.println("Volume kubus: " + k.volume());
    }
}
