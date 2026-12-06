package w3schools.javareference.arraylistmethods;
import java.util.ArrayList;

public class Add {
    public static void main(String[] args) {
        // add() = add an item to the list.
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");
        System.out.println(cars);
    }
}
