public class LuxuryBus extends Bus {
    private boolean hasWifi;

    public LuxuryBus(String make, String model, int year, int capacity, boolean hasWifi) {
        super(make, model, year, capacity);
        this.hasWifi = hasWifi;
    }

    @Override
    public void accelerate() {
        System.out.println("LuxuryBus " + getInfo() + " glides forward smoothly. WiFi: " + hasWifi);
    }
}
