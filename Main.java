package hi;

public class Main {

	public static void main(String[] args) {
        Shape s1 = new Circle();
        Shape s2 = new Rectangle();
 
        System.out.println("Circle Area: " + s1.calculateArea());
        System.out.println("Rectangle Area: " + s2.calculateArea());
    }
}
