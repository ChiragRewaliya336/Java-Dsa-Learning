package OOPs;
class Car {
    String name;
    int price;
    public void printDetails() {
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
    }
}
public class Class_Intro {
    public static class Student {
        String name;
        int age;
        int cgpa;
        public void printDetails() {
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("CGPA: " + cgpa);
        }
    }
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Chirag";
        s1.age = 20;
        s1.cgpa = 9;
        // s1.printDetails();
        changeAge(s1);
        System.out.println("Age: " + s1.age);
    }
    public static void changeAge(Student s) {
        s.age = 21;
    }
}
