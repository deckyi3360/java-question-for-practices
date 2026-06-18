import java.util.ArrayList;

public class q11Run {
    static void main(String[] args) {
        //create an array list that store the array
        ArrayList<Vehicle> fleet = new ArrayList<>();
        fleet.add(new Bike());
        fleet.add(new Bus());
        fleet.add(new Bike());
        //LOOP throw the fleet and print the rental fee
        for (Vehicle v: fleet){
            System.out.println("the rental fee is: "+ v.calculateFee());
        }
    }
}
