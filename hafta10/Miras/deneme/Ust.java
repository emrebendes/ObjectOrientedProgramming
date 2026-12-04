public class Ust {
    int a = 30;
    int b = 11;

    public Ust() {
        System.out.println("parametresiz UST constructor çalıştıı");
    }

    public Ust(int a) {
        this.a = a;
        System.out.println("ust sınıfının yapıcı fonksiyonu çalıştı....");
    }

    public void print() {
        System.out.println(this.b);
    }
}