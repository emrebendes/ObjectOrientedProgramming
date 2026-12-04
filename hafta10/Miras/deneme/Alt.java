public class Alt extends Ust {
    int b = 22;

    public Alt(int a) {

        System.out.println("Alt sınıfı yapıcı fonksiyonu çalıştı..");
    }

    public final void print() {
        System.out.println(this.b);
    }
}