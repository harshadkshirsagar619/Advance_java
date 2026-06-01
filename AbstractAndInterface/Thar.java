package AbstractAndInterface;

public class Thar extends Vechicle{

    Thar(String brand)
    {
        super(brand);
    }
    @Override
    void start() {
        System.out.println("Hello start" +brand);
    }

    public static void main(String[] args) {
            Thar t = new Thar("Mahindra");
            t.start();
            t.m1();
            Vechicle.sum();
    }
}
