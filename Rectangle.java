package hi;

public class Rectangle extends Shape{

	double l = 2;
    double b = 3;
 
    @Override
    double calculateArea() {
        return l * b;
    }
}
