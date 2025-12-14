package Polimorfisme;

public class Main {
	public static void main(String[] args) {
        Bentuk[] daftarBentuk = {
            new PersegiPanjang(2, 3),
            new BujurSangkar(2),
            new Segitiga(2, 3),
            new Lingkaran(2)
        };

        for (Bentuk b : daftarBentuk) {
            System.out.println("Luas " + b.getNama() + " adalah " + b.luas());
        }
    }
}
