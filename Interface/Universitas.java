package Interface;

public class Universitas implements Tampilkan {
    private String nama;
    private String alamat;
    private String telepon;
    private String provinsi;
    private String negara;

    public Universitas(String nama, String alamat, String telepon, String provinsi, String negara) {
        this.nama = nama;
        this.alamat = alamat;
        this.telepon = telepon;
        this.provinsi = provinsi;
        this.negara = negara;
    }

    @Override
    public void tampilkanData() {
        System.out.println("\n====Data Universitas Cianjur===\n");
        System.out.println("Nama Universitas : " + nama);
        System.out.println("Alamat           : " + alamat);
        System.out.println("Telepon          : " + telepon);
        System.out.println("Provinsi         : " + provinsi);
        System.out.println("Negara           : " + negara);
    }

}
