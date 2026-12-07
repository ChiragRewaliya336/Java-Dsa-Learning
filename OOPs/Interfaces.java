package OOPs;

public class Interfaces {
    public static interface Vehicle {
        void start();
        void stop();
    }
    public static interface Car extends Vehicle {
        void sterring();
        default void testing(){
            System.out.println("Car is being tested");
        }
    }
    public static class Tata implements Car{ //you can also inherit here vehicle class using , operator. 
        public void start(){
            System.out.println("Tata car is starting");
        }
        public void stop(){
            System.out.println("Tata car is stopping");
        }
        public void sterring(){
            System.out.println("Tata car is steering");
        }
    }
    public static void main(String[] args) {
        Tata t = new Tata();
        t.start();
        t.sterring();
        t.stop();
        t.testing();
    }
}
