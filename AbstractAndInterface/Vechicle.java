package AbstractAndInterface;

public abstract class Vechicle {

    String brand;

    Vechicle(String brand)
    {
        this.brand = brand;
    }

    public static void sum()
    {
        System.out.println("Static method");
    }



    abstract void start();

    public void m1()
    {
        System.out.println("Hello Jii");
    }

}
