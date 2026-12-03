import java.util.Scanner;

class KonversiBiner {
    private int desimal;

    KonversiBiner(int desimal) {
        this.desimal = desimal;
    }

    String keBiner() {
        if (desimal == 0) return "0";
        int n = desimal;
        String biner = "";
        while (n > 0) {
            biner = (n % 2) + biner;
            n = n / 2;
        }
        return biner;
    }
}

public class Biner {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat (>= 0): ");
        int n = input.nextInt();

        KonversiBiner k = new KonversiBiner(n);
        System.out.println("Biner dari " + n + " = " + k.keBiner());
        input.close();
    }
}
