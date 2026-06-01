package AbstractAndInterface;

public interface Fruits {

    static  void size()
    {
        System.out.println("The size of Fruits must be big");
    }

    default void Taste()
    {
        System.out.println("The taste of fruits must be Sweets");
    }

    void quality();
}

class mango implements Fruits
{
    @Override
    public void quality() {
        System.out.println("The of fruits is good");
    }

    @Override
    public void Taste() {
        Fruits.super.Taste();
    }

    public static void main(String[] args) {
        Fruits c = new mango();
        c.quality();
        c.Taste();
        Fruits.size();
    }
}
