// Ian Ngechu
//CT100/G/22266/24

public class Vehicle {

    // Fields
     protected String brand;
    protected String model;
    protected int year;
    //Protected so that the subclass Car can access the fields directly

    // Constructor
    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    // Method to display details
    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
}