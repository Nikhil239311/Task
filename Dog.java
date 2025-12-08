package hi;

class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Dog barks");
    }
 
    public static void main(String[] args) {
        Dog d = new Dog();
        d.makeSound();
    }
	
}