package inventory;

import inventory.enums.*;

public class Main {
    public static void main(String[] args) {
        Car m4 = new Car(Make.BMW, "M4", Gearbox.AUTOMATIC, Colour.BLACK, Bodystyle.COUPE,
                          Condition.NEW, 2025, 0, 2, 2, 60, 100000);
        Car m3 = new Car(Make.BMW, "M3", Gearbox.MANUAL, Colour.GOLD, Bodystyle.CONVERTIBLE,
                Condition.BRAND_NEW, 2025, 500, 2, 4, 40, 85000);

        Car cclass = new Car(Make.MERCEDES, "C-Class", Gearbox.AUTOMATIC, Colour.BLACK, Bodystyle.ESTATE,
                Condition.USED, 2020, 255, 5, 4, 50, 35000);

        Car rs6 = new Car(Make.AUDI, "RS6", Gearbox.AUTOMATIC, Colour.RED, Bodystyle.HATCHBACK,
                Condition.BRAND_NEW, 2023, 591, 5, 5, 60, 120000);

        Car x5 = new Car(Make.BMW, "X5", Gearbox.AUTOMATIC, Colour.BLACK, Bodystyle.PICKUP,
                Condition.USED, 2019, 335, 5, 5, 70, 45000);

        Car r8 = new Car(Make.AUDI, "R8", Gearbox.MANUAL, Colour.BLUE, Bodystyle.COUPE,
                Condition.BRAND_NEW, 2024, 610, 2, 2, 80, 160000);

//        for (Car cars : Car.getCarDB()) {
//            System.out.println(cars.toString() + "\n");
//        } note to self only to display all cars
        Inventory.searchCars(car -> car.getColour() == Colour.BLACK && car.getFuelCapacity() > 50)
                .stream().map(Car::toString)
                .forEach(System.out::println);

    }
}
