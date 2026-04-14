public abstract class Vehicle {
    protected String make;
    protected String model;
    protected int year;

    public Vehicle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();

    public String getInfo() {
        return make + " " + model + " (" + year + ")";
    }
}
