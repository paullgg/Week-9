package Week9;

public class Bike extends Vehicle {

    private int engineCapacity;

    public Bike(int vehicleID, String brand, double basePrice, int engineCapacity) {
        super(vehicleID, brand, basePrice);
        this.engineCapacity = engineCapacity;
    }

    public double calculateFinalPrice() {
        double tax = basePrice * 0.13;
        return basePrice + tax;
    }

    public void displayBikeInfo() {
        displayVehicleInfo();
        System.out.println(engineCapacity);
        System.out.println(calculateFinalPrice());
    }
}