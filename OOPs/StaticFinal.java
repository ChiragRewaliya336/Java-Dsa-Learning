package OOPs;
class Cricketer{
    final String country = "India";
    String name;
    int runs;
    double avg;
}
class Cricketers{
    static String country = "India";
    String name;
    int runs;
    double avg;
}
public class StaticFinal {
    public static void main(String[] args) {
        Cricketer c1 = new Cricketer();
        c1.name = "Virat Kohli";
        c1.runs = 16000;
        c1.avg = 60.0;
        // c1.country = "Australia"; // This line will give an error because country is final and cannot be changed
        // System.out.println(Cricketer.country); cannot access final variable like this 
        System.out.println(c1.country);

        // Static variable example
        Cricketers c2 = new Cricketers();
        c2.name = "Rohit Sharma";
        c2.runs = 12000;
        c2.avg = 48.0;
        System.out.println(Cricketers.country);
        Cricketers.country = "Australia";
        Cricketers c3 = new Cricketers();
        c3.name = "Steve Smith";
        c3.runs = 8000;
        c3.avg = 42.0;
        System.out.println(Cricketers.country); 
    }
}
