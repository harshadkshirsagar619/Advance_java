package AbstractAndInterface;

public class NewDemo extends Demo{

    public NewDemo()
    {
        System.out.println("New Demo contructor Called");
    }

    @Override
    void sum(int a,int b) {
        int c = a+b;
        System.out.println("sum : "+c);
    }

    public static void main(String[] args) {
        Demo d = new NewDemo();
        d.sum(5,6);
    }
}
