class PersegiPanjang {
    double panjang;
    double lebar;

    PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    double luas() {
        return panjang * lebar;
    }

    double luasSisa(PersegiPanjang dalam) {
        return this.luas() - dalam.luas();
    }
}

public class LuasBidang {
    public static void main(String[] args) {
        PersegiPanjang luar  = new PersegiPanjang(10, 5);
        PersegiPanjang putih = new PersegiPanjang(8, 4);

        System.out.println("Luas bidang besar : " + luar.luas());
        System.out.println("Luas bidang putih : " + putih.luas());
        System.out.println("Luas bidang hitam : " + luar.luasSisa(putih));
    }
}
