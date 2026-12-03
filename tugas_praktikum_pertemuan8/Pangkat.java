import java.util.Scanner;

class HitungPangkat {
    private double basis;
    private int eksponen;

    HitungPangkat(double basis, int eksponen) {
        this.basis = basis;
        this.eksponen = eksponen;
    }

    double hitung() {
        double hasil = 1;
        for (int i = 0; i < Math.abs(eksponen); i++) {
            hasil *= basis;
        }
        return (eksponen < 0) ? 1 / hasil : hasil;
    }
}

public class Pangkat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan pokok : ");
        double a = input.nextDouble();
        System.out.print("Masukkan pangkat       : ");
        int b = input.nextInt();

        HitungPangkat p = new HitungPangkat(a, b);
        System.out.println(a + " pangkat " + b + " = " + p.hitung());
        input.close();
    }
}
