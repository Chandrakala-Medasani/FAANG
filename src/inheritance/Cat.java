package inheritance;

public class Cat extends Animal{

    @Override
    public void makeSound() {
        System.out.println("Bark");
    }

    public static void main(String[] args) {

        Cat c = new Cat();
        c.makeSound();
    }
}
