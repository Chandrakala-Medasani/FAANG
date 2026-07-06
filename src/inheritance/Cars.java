package inheritance;

public class Cars extends Vehicles{

    Cars(){
        super();
        System.out.println("Car is created");
    }

    public static void main(String[] args) {
        Cars c = new Cars();
    }
}
