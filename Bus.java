public class Bus extends Vehicle {
    protected int capacity;

    public Bus(String make, String model, int year, int capacity) {
        super(make, model, year);
        this.capacity = capacity;
    }

    @Override
    public void accelerate() {
        System.out.println("Bus " + getInfo() + " accelerates slowly.");
    }

    @Override
    public void stop() {
        System.out.println("Bus stopped.");
    }

    @Override
    public void gas() {
        System.out.println("Bus refueling.");
    }
}
