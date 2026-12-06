package w3schools.javareference.arraylistmethods;
import java.util.ArrayList;

public class AddAll {
    public static void main(String[] args) {
        // addAll() = add items from one list into another.
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");

        ArrayList<String> brands = new ArrayList<String>();
        brands.add("Microsoft");
        brands.add("W3Schools");
        brands.add("Apple");

        brands.addAll(cars);

        System.out.println(brands);
    }
}
