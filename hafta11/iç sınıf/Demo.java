public class Demo {
    public static void main(String[] args) {
        Hesap ali  = new Hesap("Ali", 100);
        Hesap ayse = new Hesap("Ayşe", 500);

        ali.paraYatir(50);
        ali.paraCek(30);
        ayse.paraCek(200);
        ali.paraCek(1000);        // yetersiz bakiye: işlem kaydı oluşmaz

        ali.ekstreYazdir();
        ayse.ekstreYazdir();
    }
}