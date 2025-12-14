package No7;

public class Main {
    public static void main(String[] args) {
        Mobil mobil = new Mobil("SUV-X", "Toyota Fortuner", "SUV");
        Pesawat pesawat = new Pesawat("Boeing-737", "Garuda Indonesia", "Komersial");
        KapalLaut kapal = new KapalLaut("OceanX", "KM Kelud", "Penumpang");

        mobil.informasi();
        pesawat.informasi();
        kapal.informasi();
    }
}