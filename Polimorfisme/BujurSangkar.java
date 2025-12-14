package Polimorfisme;

public class BujurSangkar extends Bentuk {
    private double sisi;

    public BujurSangkar(double sisi) {
        this.sisi = sisi;
    }

    @Override
    public double luas() {
        return sisi * sisi;
    }
    
    @Override
    public String getNama() {
        return "Bujur Sangkar";
    }
    
}
