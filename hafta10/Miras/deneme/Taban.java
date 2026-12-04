public class Taban extends Alt {
    int c = 99;
    int b = 33;

    public Taban(int a) {
        super(a);
        System.out.println("taban sınıfı constructor metodu çalıştıı");
    }

    public final void print() {
        System.out.println(this.b);
    }

}
