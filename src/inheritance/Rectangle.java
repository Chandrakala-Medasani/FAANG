package inheritance;

public class Rectangle extends Shape{

    public void getArea(){
        int l=5;
        int b = 3;
        System.out.println(l*b);
    }

    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.getArea();
    }
}
