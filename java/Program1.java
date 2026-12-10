interface Chargeable {
    void charge();
}

class Vehicle {
    String brand;

    Vehicle(String brand) {
        this.brand = brand;
        System.out.println("Vehicle constructor");
    }

    void display() {
        System.out.println("Brand: " + brand);
    }
}

class Car extends Vehicle {
    int seats;

    Car(String brand, int seats) {
        super(brand);
        this.seats = seats;
        System.out.println("Car constructor");
    }

    void display() {
        super.display();
        System.out.println("Seats: " + seats);
    }
}

class ElectricCar extends Car implements Chargeable {
    int battery;

    ElectricCar(String brand, int seats, int battery) {
        super(brand, seats);
        this.battery = battery;
        System.out.println("ElectricCar constructor");
    }

    void display() {
        super.display();
        System.out.println("Battery: " + battery + " kWh");
    }

    public void charge() {
        System.out.println("ElectricCar is charging");
    }
}

public class Program1 {
    public static void main(String[] args) {
        Vehicle v = new ElectricCar("Tesla", 5, 75); // Vehicle reference
        v.display(); // runtime polymorphism
        Chargeable c = (Chargeable) v; // Chargeable reference
        c.charge();
    }
}
