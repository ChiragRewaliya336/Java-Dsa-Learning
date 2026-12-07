package OOPs;

public class Polymorphism {
    public static class Dog {
        void sound() {
            System.out.println("Woof");
        }
    }
    public static class Cat {
        void sound() {
            System.out.println("Meow");
        }
    }
    public static class Lion {
        void sound() {
            System.out.println("Roar");
        }
    }
    public static void main(String[] args) {
        Dog dog = new Dog();
        Cat cat = new Cat();
        Lion lion = new Lion();
        dog.sound();
        cat.sound();
        lion.sound();
    }
}