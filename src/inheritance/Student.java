package inheritance;

public class Student extends Person{
    @Override
    public void display(){
        super.display();
        System.out.println("I am a student");
    }

    public static void main(String[] args) {

        Student s = new Student();
        s.display();
    }
}
