package hi;

public class Circle extends Shape {

	 double radius = 5;
	 
	    @Override
	    double calculateArea() {
	        return Math.PI * radius * radius;
	    }

}
