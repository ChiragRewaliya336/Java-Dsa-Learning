package OOPs;

public class Fractions {
    public static class Fraction {
        int num;
        int den;
        Fraction(int num , int den){
            this.num = num;
            this.den = den;
        }
        void display(){
            System.out.println("Fraction: " + num + "/" + den);
        }
        void add(Fraction f){
            this.num = this.num * f.den + f.num * this.den;
            this.den = this.den * f.den;
        }
        void multiply(Fraction f){
            this.num = this.num * f.num;
            this.den = this.den * f.den;
        }
        void subtract(Fraction f){
            this.num = this.num * f.den - f.num * this.den;
            this.den = this.den * f.den;
        }
        void divide(Fraction f){
            if(this.den == 0 || f.num == 0){
                System.out.println("Error: Division by zero please check the values of the fractions");
                return;
            }
            this.num = this.num * f.den;
            this.den = this.den * f.num;
            simplify();
        }
        void simplify(){
            boolean isNegative = (num*den<0) ? true :false;
            num = Math.abs(num);
            den = Math.abs(den);
            int gcd = 1;
            for(int i = 1; i <= Math.min(num, den); i++){
                if(num % i == 0 && den % i == 0){
                    gcd = i;
                }
            }
            num /= gcd;
            den /= gcd;
            if(isNegative){
                num = -num;
            }
        }
    }
    public static void main(String[] args) {
        Fraction f1 = new Fraction(1, 2);
        Fraction f2 = new Fraction(1, 3);
        f1.add(f2);
        f1.display();
        f1.multiply(f2);
        f1.display();
        f1.subtract(f2);
        f1.display();
        f1.divide(f2);
        f1.display();
    }
}
