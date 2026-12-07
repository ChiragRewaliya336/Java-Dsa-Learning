package OOPs;

public class Constructor {
    public static class Car{
        int modelYear;
        String modelName;
        Car(){
        }
        Car(int year , String name){
            modelYear = year;
            modelName = name;
        }
    }
    public static void main(String[] args) {
        Car car1 = new Car(2020, "Toyota");
        System.out.println("Car 1: " + car1.modelYear + " " + car1.modelName);
        Car car2 = new Car();
        car2.modelYear = 2021;
        car2.modelName = "Honda"; // Using default constructor to create car2 and then setting values without default constructor creation it will give us error
    }
}
