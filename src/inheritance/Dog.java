package inheritance;

public class Dog extends Animals{

    String color = "Black";

    public void display(){
        System.out.println(super.color);
        System.out.println(color);
    }

    public static void main(String[] args) {
        Dog d = new Dog();
        d.display();
    }
}
