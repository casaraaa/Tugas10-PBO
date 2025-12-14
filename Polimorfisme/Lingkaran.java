package Polimorfisme;

public class Lingkaran extends Bentuk {
    private double r;

    public Lingkaran(double r) {
        this.r = r;
    }

    @Override
    public double luas() {
        return Math.PI * r * r;
    }
    
    @Override
    public String getNama() {
        return "Lingkaran";
    }
    
}