public class Sedan extends Vehicle implements Automobile {

    public Sedan(String make, String model, int year) {
        super(make, model, year);
    }

    @Override
    public void accelerate() {
        System.out.println("Sedan " + getInfo() + " accelerates normally.");
    }

    public void accelerate(int speed) {
        System.out.println("Sedan accelerating to " + speed + " km/h.");
    }

    public void accelerate(int speed, int time) {
        System.out.println("Sedan accelerating to " + speed + " km/h in " + time + " seconds.");
    }

    @Override
    public void stop() {
        System.out.println("Sedan stopped.");
    }

    @Override
    public void gas() {
        System.out.println("Sedan refueling.");
    }

    @Override
    public void startEngine() {
        System.out.println("Sedan engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Sedan engine stopped.");
    }
}
