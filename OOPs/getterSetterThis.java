package OOPs;

public class getterSetterThis {
    public static class StudentData{
        String name;
        private int roll=136;
        void getRoll(){
            System.out.println(name+"'s roll number is "+roll);
        }
        void setRoll(int roll){
            this.roll = roll;
            System.out.println(name+"'s roll number is changed to "+roll);
            System.out.println(name+"'s roll number is changed to "+this.roll);
        }
        void trial(){
            System.out.println("Now the private roll number is "+this.roll);
        }
    }
    // the priavte variable's value can be changed temporarily by using the setter method and can be accessed by using the getter method. 
    // But cann't be changed permanently .
    public static void main(String[] args) {
        StudentData s1 = new StudentData();
        s1.name = "Chirag";
        s1.getRoll();
        s1.setRoll(101);
        s1.getRoll();
        s1.trial();
        StudentData s2 = new StudentData();
        s2.name = "Rohit";
        s2.getRoll();
        s2.setRoll(102);
        s2.getRoll();
        s2.trial();
    }
}
