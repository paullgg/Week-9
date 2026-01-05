package Week9;

public class Car extends Vehicle {

    private int numberOfDoors;
    private String fuelType;

    public Car(int vehicleID, String brand, double basePrice,
               int numberOfDoors, String fuelType) {

        super(vehicleID, brand, basePrice);
        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
    }

    public double calculateFinalPrice() {
        double tax = basePrice * 0.13;  
        double luxuryCharge = basePrice * 0.05;
        return basePrice + tax + luxuryCharge;
    }

    public void displayCarInfo() {
        displayVehicleInfo();
        System.out.println(numberOfDoors);
        System.out.println(fuelType);
        System.out.println(calculateFinalPrice());
    }
}