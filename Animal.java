package Week3_Tutorial;

// Declaring Animal as a final class
final class Task3 {

    public void eat() {
        System.out.println("Animal is eating.");
    }
}

// Trying to inherit Animal class
class Dog extends Animal {

    public void bark() {
        System.out.println("Dog is barking.");
    }
}

// Main Class
public class AnimalTest {

    public static void main(String[] args) {

        Animal animal = new Animal();
        animal.eat();

        Dog dog = new Dog();
        dog.eat();
        dog.bark();
    }
}