package inventory;

import inventory.enums.*;

import java.util.ArrayList;

public class Car {

    private static ArrayList<Car> carDB = new ArrayList<>();

    private final Make make;
    private final String model;
    private final Gearbox gearbox;
    private final Colour colour;
    private final Bodystyle bodyStyle;
    private Condition condition;

    private final int year;
    private int mileage;
    private final int doors;
    private final int seats;
    private final int fuelCapacity;

    private double price;

    private boolean sold = false;

    public Car(Make make, String model, Gearbox gearbox, Colour colour, Bodystyle bodyStyle, Condition condition, int year, int mileage, int doors, int seats, int fuelCapacity, double price) {
        this.make = make;
        this.model = model;
        this.gearbox = gearbox;
        this.colour = colour;
        this.bodyStyle = bodyStyle;
        this.condition = condition;
        this.year = year;
        this.mileage = mileage;
        this.doors = doors;
        this.seats = seats;
        this.fuelCapacity = fuelCapacity;
        this.price = price;

        carDB.add(this);
    }

    public Make getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public Gearbox getGearbox() {
        return gearbox;
    }

    public int getYear() {
        return year;
    }

    public int getMileage() {
        return mileage;
    }

    public double getPrice() {
        return price;
    }

    public Colour getColour() {
        return colour;
    }

    public Bodystyle getBodyStyle() {
        return bodyStyle;
    }

    public int getDoors() {
        return doors;
    }

    public int getSeats() {
        return seats;
    }

    public int getFuelCapacity() {
        return fuelCapacity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void increaseMileage(int factor) {
        mileage += factor;
    }

    public Condition getCondition() {
        return condition;
    }

    public boolean isSold() {
        return sold;
    }

    public void setSold(boolean sold) {
        this.sold = sold;
    }

    public static ArrayList<Car> getCarDB() {
        return carDB;
    }

    public String toString() {
        return "\n--------------------------------------" +
                "\nMake: " + getMake() +
                "\nModel: " + getModel() +
                "\nYear: " + getYear() +
                "\nMileage: " + getMileage() +
                "\nGearbox: " + getGearbox() +
                "\nCondition: " + getCondition() +
                "\nColour: " + getColour() +
                "\nBodystyle: " + getBodyStyle() +
                "\nDoors: " + getDoors() +
                "\nSeats: " + getSeats() +
                "\nFuel Capacity: " + getFuelCapacity() +
                "\n--------------------------------------\n";
    }

    public void setCondition(Condition newCondition) {
        this.condition = newCondition;
    }
}
