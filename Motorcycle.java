public class Motorcycle extends Vehicle {

    public Motorcycle(String make, String model, int year) {
        super(make, model, year);
    }

    @Override
    public void accelerate() {
        System.out.println("Motorcycle " + getInfo() + " accelerates quickly.");
    }

    @Override
    public void stop() {
        System.out.println("Motorcycle stopped.");
    }

    @Override
    public void gas() {
        System.out.println("Motorcycle refueling.");
    }
}
