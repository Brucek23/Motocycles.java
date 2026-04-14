public class SportsCar extends Vehicle implements Automobile {

    public SportsCar(String make, String model, int year) {
        super(make, model, year);
    }

    @Override
    public void accelerate() {
        System.out.println("SportsCar " + getInfo() + " accelerates very fast.");
    }

    @Override
    public void stop() {
        System.out.println("SportsCar stopped.");
    }

    @Override
    public void gas() {
        System.out.println("SportsCar refueling.");
    }

    @Override
    public void startEngine() {
        System.out.println("SportsCar engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println("SportsCar engine stopped.");
    }
}
