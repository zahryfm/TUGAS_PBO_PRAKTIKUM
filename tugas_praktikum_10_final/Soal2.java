package tugas_praktikum_10_final;
// Soal 2: Interface

interface DataUniversitas {
    void tampilkanData();
}

class UniversitasCianjur implements DataUniversitas {
    @Override
    public void tampilkanData() {
        System.out.println("Data Universitas Cianjur");
        System.out.println("------------------------------------------");
        System.out.println("Nama Universitas : Universitas Suryakancana");
        System.out.println("Alamat           : Pasir Gede");
        System.out.println("Telepon          : 08123-3210-3123");
        System.out.println("Provinsi         : Jawa Barat");
        System.out.println("Negara           : Indonesia");
    }
}

public class Soal2 {
    public static void main(String[] args) {
        DataUniversitas data = new UniversitasCianjur();
        data.tampilkanData();
    }
}
