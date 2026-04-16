package kuaför;
interface Ucretlendirilebilir {
    double fiyatHesapla();
}

public class Hizmet implements Ucretlendirilebilir {
    private String ad;
    private double fiyat;
    public Hizmet(String ad, double fiyat) { this.ad = ad; this.fiyat = fiyat; }
    public String getAd() { return ad; }
    public double fiyatHesapla() { return fiyat; }
}