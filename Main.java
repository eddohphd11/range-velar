// Abstract Parent Class (Abstraction)
abstract class RangeRoverVelar {

    // Encapsulation - Private Variables
    private String model;
    private int year;

    // Constructor
    public RangeRoverVelar(String model, int year) {
        this.model = model;
        this.year = year;
    }

    // Getter Methods
    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    // Setter Methods
    public void setModel(String model) {
        this.model = model;
    }

    public void setYear(int year) {
        this.year = year;
    }

    // Normal Method
    public void displayDetails() {
        System.out.println("Model  :  " + model);
        System.out.println("Year   :  " + year);
    }

    // Abstract Method
    public abstract void engineType();
}



// Child Class 1
class VelarSE extends RangeRoverVelar {

    public VelarSE(String model, int year) {
        super(model, year);
    }

    @Override
    public void engineType() {
        System.out.println("Engine :  2.0L Turbocharged Petrol Engine");
    }
}



// Child Class 2
class VelarDynamic extends RangeRoverVelar {

    public VelarDynamic(String model, int year) {
        super(model, year);
    }

    @Override
    public void engineType() {
        System.out.println("Engine :  3.0L Mild Hybrid Diesel Engine");
    }
}



// Main Class
public class Main {

    public static void main(String[] args) {

        // Polymorphism
        RangeRoverVelar car1 = new VelarSE("Range Rover Velar SE", 2024);
        RangeRoverVelar car2 = new VelarDynamic("Range Rover Velar Dynamic", 2025);

       
        System.out.println("        RANGE ROVER VELAR");
        
        System.out.println("\nCAR 1");
        System.out.println("-------------------------");
        car1.displayDetails();
        car1.engineType();

        System.out.println("\nCAR 2");
        System.out.println("-------------------------");
        car2.displayDetails();
        car2.engineType();

        // Encapsulation Demonstration
        
        
      
        System.out.println("Updating Car 1 Year");
        System.out.println("-------------------------");

        car1.setYear(2026);

        System.out.println("Model  :  " + car1.getModel());
        System.out.println("Year   :  " + car1.getYear());

        System.out.println("\nProgram Finished Successfully.");
    }
}