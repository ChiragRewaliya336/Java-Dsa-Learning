package OOPs;

public class Inheritance {
    public static class Vehicle{
        void start(){
            System.out.println("Vehicle is starting");
        }
        void stop(){
            System.out.println("Vehicle is stopping");
        }
    }
    public static class Car extends Vehicle{
        void start(){
            System.out.println("Car is starting");
        }
        void stop(){
            System.out.println("Car is stopping");
        }
    }
    public static class Tata extends Car{
        void safety(){
            System.out.println("Tata car is safe");
        }
    }
    public static class Bike extends Vehicle {
        void fav(){
            System.out.println("Bike is my favourite vehicle..");
        }
    }
    public static void main(String[] args){
        Vehicle v = new Vehicle();
        v.start();
        Car c = new Car();
        c.start();
        Tata t = new Tata();
        t.safety();
        t.start();
        Bike b = new Bike();
        b.fav();
    }
}
