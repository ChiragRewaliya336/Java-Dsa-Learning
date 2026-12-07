package OOPs;

class Students {
    String name;
    private int rollNo= 101;
    double cgpa;
    void display() { //getter method to access private variable rollNo
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("CGPA: " + cgpa);
    }
    void changeRollNo(int newRollNo) { //setter method to change private variable rollNo
        rollNo = newRollNo;
    }
}
public class PrivateKeyword {
    public static void main(String[] args) {
        Students s1 = new Students();
        s1.name = "Alice";
        s1.cgpa = 3.8;
        s1.display();
        s1.changeRollNo(102); // Changing roll number using method.
        s1.display();
    }
}
