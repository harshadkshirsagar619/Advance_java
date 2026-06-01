package AbstractAndInterface;

public interface Animal {

    void makeSound();

    void eat();


}
class Dog implements Animal
{
    @Override
    public void makeSound() {
        System.out.println("Dog making Sound");
    }

    @Override
    public void eat() {
        System.out.println("Dog Eating food");
    }

    public static void main(String[] args) {
        Animal a = new Dog();
        a.makeSound();
        a.eat();
    }
}

