package kuaför;

public class Randevu {
    private static int sayac = 1;
    public int id;
    public String tarih, saat, durum = "Onaylandý";
    public musteri mus;
    public calisan cal;
    public Hizmet hiz;

    public Randevu(String t, String s, musteri m, calisan c, Hizmet h) {
        this.id = sayac++;
        this.tarih = t; this.saat = s; 
        this.mus = m; this.cal = c; this.hiz = h;
    }

    public void iptal() { this.durum = "Ýptal Edildi"; }

    @Override
    public String toString() {
        return id + " | " + tarih + " " + saat + " | " + mus.ad + " | " + cal.ad + " | " + hiz.getAd() + " | " + durum;
    }
}