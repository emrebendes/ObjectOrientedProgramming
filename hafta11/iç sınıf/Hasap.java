import java.util.ArrayList;

public class Hesap {
    private String sahip;
    private double bakiye;
    private int islemSayaci = 0;
    private ArrayList<Islem> islemler = new ArrayList<>();

    public Hesap(String sahip, double bakiye) {
        this.sahip = sahip;
        this.bakiye = bakiye;
    }

    public void paraYatir(double miktar) {
        bakiye += miktar;
        islemler.add(new Islem("YATIRMA", miktar));
    }

    public boolean paraCek(double miktar) {
        if (miktar > bakiye) return false;
        bakiye -= miktar;
        islemler.add(new Islem("ÇEKME", miktar));
        return true;
    }

    public void ekstreYazdir() {
        for (Islem i : islemler) i.yazdir();
    }

    // ---------- İÇ SINIF ----------
    public class Islem {
        private int no;
        private String tur;
        private double miktar;
        private double sonBakiye;

        private Islem(String tur, double miktar) {   // private: yalnızca Hesap oluşturabilir
            this.no = ++islemSayaci;                 // dış sınıfın private alanı
            this.tur = tur;
            this.miktar = miktar;
            this.sonBakiye = bakiye;                 // dış sınıfın private alanı
        }

        public void yazdir() {
            System.out.println(sahip + " #" + no + " " + tur + " " + miktar
                               + " TL -> bakiye: " + sonBakiye);
        }
    }
}