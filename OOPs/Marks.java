package OOPs;

public class Marks {
    public static class StudentData{
        String name;
        int rollNo;
        int [] marks;
        StudentData(){

        }
        StudentData(int s){
            marks = new int[s];
        }
        int [] mark;
        StudentData(int [] m){
            // mark= Array.copyOf(m, m.length); //Deep copy
            mark = m;
        }
    }
    public static void main(String[] args) {
        StudentData s1 = new StudentData(3);
        s1.name = "Alice";
        s1.rollNo = 101;
        StudentData s2 = new StudentData();
        s2.marks = new int[3];
        int [] m = {90, 85, 92};
        StudentData s3 = new StudentData(m);
        s3.mark[0] = 10; //Shallow copy 
        System.out.println(m[0]);
    }
}
