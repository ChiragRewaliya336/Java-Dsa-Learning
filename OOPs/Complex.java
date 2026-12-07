package OOPs;

public class Complex {
    public static class ComplexNumber {
        int x;
        int y ;
        ComplexNumber(int x, int y){
            this.x = x;
            this.y =y;
        }
        void print(){
            if(y>=0)System.out.println(x+" + i" +y);
            else System.out.println(x+" "+y+"i");
        }
        void add(ComplexNumber z){
            this.x += z.x;
            this.y += z.y;
        }
        void multiply(ComplexNumber z){
            int temp = this.x;
            this.x = (this.x * z.x) - (this.y * z.y);
            this.y = (temp * z.y) + (this.y * z.x);
        }
    }
    public static void main(String[] args) {
        ComplexNumber z1 = new ComplexNumber(2, 5);
        z1.print();
        ComplexNumber z2 = new ComplexNumber(2, -5);
        z2.print();
        z1.add(z2);
        z1.print();
        z1.multiply(z2);
        z1.print();
    }
}
