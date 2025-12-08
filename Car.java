package hi;

class Car implements Drivable {
    public void startEngine() {
        System.out.println("Car engine start .....");
    }
 
    public void stopEngine() {
        System.out.println("Car engine Stop ...");
    }
 
    public static void main(String[] args) {
        Car c = new Car();
        c.startEngine();
        c.stopEngine();
    }
}