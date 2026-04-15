import java.util.ArrayList;

class Truck {
    boolean canMakeDelivery(double deliveryDistance) {
        return false;
    }

    void makeDelivery(double distanceTravelled) {
    }
}

class OldTruck extends Truck {
    double fuelEfficiency;
    double fuelCapacity;
    double currentFuel;

    OldTruck() {
        this.fuelEfficiency = 7.2;
        this.fuelCapacity = 80;
    }

    @Override
    boolean canMakeDelivery(double deliveryDistance) {
        double fuelNeed = deliveryDistance / this.fuelEfficiency;
        return this.currentFuel >= fuelNeed;
    }

    @Override
    void makeDelivery(double distanceTravelled) {
        double fuelConsumed = distanceTravelled / this.fuelEfficiency;
        this.currentFuel = this.currentFuel - fuelConsumed;
    }
}

class NewTruck extends Truck {
    double fuelEfficiency;
    double fuelCapacity;
    double currentFuel;

    NewTruck() {
        this.fuelEfficiency = 11.3;
        this.fuelCapacity = 100;
    }

    @Override
    boolean canMakeDelivery(double deliveryDistance) {
        double fuelNeeded = deliveryDistance / this.fuelEfficiency;
        return this.currentFuel >= fuelNeeded;
    }

    @Override
    void makeDelivery(double distanceTravelled) {
        double fuelConsumed = distanceTravelled / this.fuelEfficiency;
        this.currentFuel = this.currentFuel - fuelConsumed;
    }
}

public class DeliveryCompany {
    ArrayList<NewTruck> newTrucks;
    ArrayList<OldTruck> oldTrucks;

    DeliveryCompany() {
        this.newTrucks = new ArrayList<NewTruck>();
        this.oldTrucks = new ArrayList<OldTruck>();

        for (int i = 0; i < 5; i++) {
            this.newTrucks.add(new NewTruck());
            this.oldTrucks.add(new OldTruck());
        }
    }
}