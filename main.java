
class Vehicle {

    // Private data members (Encapsulation)
    private int vehicleId;
    private String brand;
    private String model;
    private String vehicleType;
    private double rentalPrice;
    private boolean isAvailable;

    // Default constructor
    Vehicle() {
        vehicleId = 0;
        brand = "Unknown";
        model = "Unknown";
        vehicleType = "Car";
        rentalPrice = 0.0;
        isAvailable = false;
    }

    // Parameterized constructor
    Vehicle(int vehicleId, String brand, String model,
            String vehicleType, double rentalPrice,
            boolean isAvailable) {

        setVehicleId(vehicleId);
        setBrand(brand);
        setModel(model);
        setVehicleType(vehicleType);
        setRentalPrice(rentalPrice);
        this.isAvailable = isAvailable;
    }

    // Getter methods
    public int getVehicleId() {
        return vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    public boolean getIsAvailable() {
        return isAvailable;
    }

    // Setter methods with validation
    public void setVehicleId(int vehicleId) {
        if (vehicleId > 0) {
            this.vehicleId = vehicleId;
        } else {
            System.out.println("Invalid Vehicle ID");
        }
    }

    public void setBrand(String brand) {
        if (brand != null && !brand.trim().isEmpty()) {
            this.brand = brand;
        } else {
            System.out.println("Invalid Brand");
        }
    }

    public void setModel(String model) {
        if (model != null && !model.trim().isEmpty()) {
            this.model = model;
        } else {
            System.out.println("Invalid Model");
        }
    }

    public void setVehicleType(String vehicleType) {
        if (vehicleType != null &&
            (vehicleType.equalsIgnoreCase("Car") ||
             vehicleType.equalsIgnoreCase("Bike"))) {

            this.vehicleType = vehicleType;
        } else {
            System.out.println("Invalid Vehicle Type");
        }
    }

    public void setRentalPrice(double rentalPrice) {
        if (rentalPrice > 0) {
            this.rentalPrice = rentalPrice;
        } else {
            System.out.println("Invalid Rental Price");
        }
    }

    public void updateAvailability(boolean availability) {
        this.isAvailable = availability;
    }

    // Display complete vehicle details
    public void displayDetails() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Rental Price: " + rentalPrice);
        System.out.println("Available: " + isAvailable);
        System.out.println("--------------------------");
    }

    // Check availability
    public void checkAvailability() {
        if (isAvailable) {
            System.out.println("Vehicle is Available");
        } else {
            System.out.println("Vehicle is Not Available");
        }
    }
}


// Main class
public class Main {

    public static void main(String[] args) {

        // Creating object using default constructor
        Vehicle v1 = new Vehicle();

        // Creating objects using parameterized constructor
        Vehicle v2 = new Vehicle(101, "Toyota",
                "Innova", "Car", 2500, true);

        Vehicle v3 = new Vehicle(102, "Honda",
                "Activa", "Bike", 800, true);

        Vehicle v4 = new Vehicle(103, "Hyundai",
                "i20", "Car", 1800, false);

        Vehicle v5 = new Vehicle(104, "Royal Enfield",
                "Classic 350", "Bike", 1200, true);

        // Array of objects (Maximum capacity 50)
        Vehicle[] vehicles = new Vehicle[50];

        // Storing objects in array
        vehicles[0] = v1;
        vehicles[1] = v2;
        vehicles[2] = v3;
        vehicles[3] = v4;
        vehicles[4] = v5;

        int count = 5;

        // Display all vehicle details
        System.out.println("ALL VEHICLE DETAILS");

        for (int i = 0; i < count; i++) {
            vehicles[i].displayDetails();
        }

        // Display only available vehicles
        System.out.println("\nAVAILABLE VEHICLES");

        for (int i = 0; i < count; i++) {
            if (vehicles[i].getIsAvailable()) {
                vehicles[i].displayDetails();
            }
        }

        // Search vehicle using ID
        int searchId = 102;
        boolean found = false;

        System.out.println("\nSEARCH VEHICLE");

        for (int i = 0; i < count; i++) {
            if (vehicles[i].getVehicleId() == searchId) {
                vehicles[i].displayDetails();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Vehicle Not Found");
        }

        // Update rental price using setter
        System.out.println("\nUPDATE RENTAL PRICE");

        vehicles[1].setRentalPrice(1000);

        System.out.println("Updated Rental Price: "
                + vehicles[1].getRentalPrice());

        // Change vehicle availability
        System.out.println("\nUPDATE AVAILABILITY");

        vehicles[1].updateAvailability(false);

        vehicles[1].checkAvailability();

        // Display updated vehicle information
        System.out.println("\nUPDATED VEHICLE DETAILS");

        vehicles[1].displayDetails();
    }
}
