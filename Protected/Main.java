package Protected;

public class Main {
    public static void main(String[] args) {

        Komik komik = new Komik("Naruto", "Masashi Kishimoto", 200);
        Games game = new Games("Minecraft", "Markus Persson", 50);

        komik.getInfoProduk();
        game.getInfoProduk();
    }
}
