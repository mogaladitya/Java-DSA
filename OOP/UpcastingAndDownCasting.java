class Animal {
    void makeSound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    void makeSound() {
        System.out.println("Bark");
    }

    void fetch() {
        System.out.println("Fetching the ball");
    }
}

public class UpcastingAndDownCasting {
    public static void main(String[] args) {
        // Upcasting
        Animal myAnimal = new Dog();

        
            Dog myDog = (Dog) myAnimal; // Explicit downcasting
            myDog.makeSound(); // Output: Bark
            myDog.fetch(); // Output: Fetching the ball
      
    }
}