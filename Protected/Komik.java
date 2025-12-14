package Protected;

public class Komik extends Produk {
    private int jumlahHalaman;

    public Komik(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void getInfoProduk() {
        System.out.println("Komik: " + this.judul + " oleh " + this.penulis +
                           " - " + this.jumlahHalaman + " halaman");
    }
}
