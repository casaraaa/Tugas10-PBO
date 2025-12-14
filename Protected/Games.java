package Protected;

public class Games extends Produk {
    private int waktuMain;

    public Games(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public void getInfoProduk() {
        System.out.println("Game: " + this.judul + " oleh " + this.penulis +
                           " - " + this.waktuMain + " jam main");
    }
}
