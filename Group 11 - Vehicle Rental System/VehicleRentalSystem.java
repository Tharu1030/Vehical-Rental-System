import java.util.Scanner;

interface Bookable {
    boolean isAvailable();
    void setAvailable(boolean status);
    void displayDetails();
}

abstract class Vehicle implements Bookable {
    private String vehicleId;
    private String type;
    private String driverName;
    private double pricePerKm;
    private boolean available;

    Vehicle(String vehicleId, String type, String driverName, double pricePerKm) {
        this.vehicleId = vehicleId;
        this.type = type;
        this.driverName = driverName;
        this.pricePerKm = pricePerKm;
        this.available = true;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public String getType() {
        return type;
    }

    public String getDriverName() {
        return driverName;
    }

    public double getPricePerKm() {
        return pricePerKm;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean status) {
        this.available = status;
    }

    public void displayDetails() {
        System.out.println(vehicleId + " | " + type + " | Driver: " + driverName +
                           " | Rs. " + pricePerKm + "/km | Available: " + available);
    }
}

class Car extends Vehicle {
    Car(String vehicleId, String type, String driverName, double pricePerKm) {
        super(vehicleId, type, driverName, pricePerKm);
    }
}

class Bike extends Vehicle {
    Bike(String vehicleId, String type, String driverName, double pricePerKm) {
        super(vehicleId, type, driverName, pricePerKm);
    }
}

class Van extends Vehicle {
    Van(String vehicleId, String type, String driverName, double pricePerKm) {
        super(vehicleId, type, driverName, pricePerKm);
    }
}

class ThreeWheeler extends Vehicle {
    ThreeWheeler(String vehicleId, String type, String driverName, double pricePerKm) {
        super(vehicleId, type, driverName, pricePerKm);
    }
}

class Booking {
    private String bookingId;
    private Vehicle vehicle;
    private String customerName;
    private double distance;

    public Booking(String bookingId, Vehicle vehicle, String customerName, double distance) {
        this.bookingId = bookingId;
        this.vehicle = vehicle;
        this.customerName = customerName;
        this.distance = distance;
    }

    public double calculateCost() {
        return distance * vehicle.getPricePerKm();
    }

    public void displayBooking() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer: " + customerName);
        System.out.println("Vehicle: " + vehicle.getVehicleId() + " (" + vehicle.getType() + ")");
        System.out.println("Driver: " + vehicle.getDriverName());
        System.out.println("Distance: " + distance + " km");
        System.out.println("Total Cost: Rs. " + calculateCost());
    }
}

class VehicleRentalSystem {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        Vehicle[] vehicles = new Vehicle[4];
        vehicles[0] = new Car("C101", "Car", "Kamal", 50);
        vehicles[1] = new Bike("B102", "Bike", "Nimal", 20);
        vehicles[2] = new Van("V103", "Van", "Sunil", 70);
        vehicles[3] = new ThreeWheeler("T104", "Three-Wheeler", "Amal", 30);

        Booking[] bookings = new Booking[100];
        int bookingCount = 0;
        int bookingIdCounter = 1;

        while (true) {
            System.out.println("\n--- Vehicle Rental System ---");
            System.out.println("1. View Available Vehicles");
            System.out.println("2. Book a Vehicle");
            System.out.println("3. View All Bookings");
            System.out.println("4. Exit");
            System.out.print("Select Option: ");
            int choice = scan.nextInt();
            scan.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.println("\nAvailable Vehicles:");
                    for (Vehicle v : vehicles) {
                        if (v.isAvailable()) {
                            v.displayDetails();
                        }
                    }
                    break;

                case 2:
                    System.out.println("\nAvailable Vehicles:");
                    for (Vehicle v : vehicles) {
                        if (v.isAvailable()) {
                            v.displayDetails();
                        }
                    }

                    System.out.print("Enter Vehicle ID to book: ");
                    String vehicleId = scan.nextLine();

                    Vehicle selected = null;
                    for (Vehicle v : vehicles) {
                        if (v.getVehicleId().equalsIgnoreCase(vehicleId) && v.isAvailable()) {
                            selected = v;
                            break;
                        }
                    }

                    if (selected == null) {
                        System.out.println("Vehicle not found or already booked.");
                        break;
                    }

                    System.out.print("Enter Your Name: ");
                    String name = scan.nextLine();

                    System.out.print("Enter Distance (in km): ");
                    double distance = scan.nextDouble();
                    scan.nextLine(); 

                    String bookingId = "B" + bookingIdCounter++;
                    Booking booking = new Booking(bookingId, selected, name, distance);
                    bookings[bookingCount++] = booking;
                    selected.setAvailable(false);

                    System.out.println("Booking Successful!");
                    booking.displayBooking();
                    break;

                case 3:
                    if (bookingCount == 0) {
                        System.out.println("No bookings available.");
                    } else {
                        System.out.println("\n---------------------");
                        for (int i = 0; i < bookingCount; i++) {
                            bookings[i].displayBooking();
                            System.out.println();
                        }
                    }
                    break;

                case 4:
                    System.out.println("Exiting... Thank you!");
                    return;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}