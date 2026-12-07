package OOPs;

public class Elevators {
    public static class Elevator {
        private int maxOccupancy=8;
        int currentOccupancy=0;
        Elevator(int currentOccupancy){
            this.currentOccupancy = currentOccupancy;
            if(currentOccupancy > maxOccupancy){
                int extra = currentOccupancy - maxOccupancy;
                System.out.println("Elevator is overloaded");
                System.out.println(extra+ "people need to get out");
            }
            else{
                System.out.println("Elevator is not overloaded");
            }
        }
    }
    public static void main(String[] args) {
        // Elevator e1 = new Elevator(10);
        // Elevator e2 = new Elevator(5);
    }
}