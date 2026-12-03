import java.util.Scanner;

class HitungFaktorial {
    private int n;

    HitungFaktorial(int n) {
        this.n = n;
    }

    long hitung() {
        long hasil = 1;
        for (int i = 2; i <= n; i++) {
            hasil *= i;
        }
        return hasil;
    }
}

public class Faktorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan: ");
        int n = input.nextInt();

        if (n < 0) {
            System.out.println("Faktorial bilangan negatif tidak terdefinisi.");
        } else {
            HitungFaktorial f = new HitungFaktorial(n);
            System.out.println(n + "! = " + f.hitung());
        }
        input.close();
    }
}
