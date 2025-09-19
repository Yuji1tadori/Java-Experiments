/* Write a program in java to check if a class can extends 
another class and can implement one and more than one interface. */

class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

interface Pet {
    void play();
}

interface Trainable {
    void train();
}

class Dog extends Animal implements Pet, Trainable {
    @Override
    public void play() {
        System.out.println("Dog loves to play fetch!");
    }

    @Override
    public void train() {
        System.out.println("Dog is being trained.");
    }
}

public class MainA {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat();      // From Animal
        dog.play();     // From Pet
        dog.train();    // From Trainable
    }
}
