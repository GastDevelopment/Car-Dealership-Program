package inventory;

import java.util.List;
import java.util.function.Predicate;

public class Inventory {

    public static List<Car> searchCars(Predicate<Car> condition) {
        return Car.getCarDB().stream()
                .filter(condition)
                .toList();
    }
}
