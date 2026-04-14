public class Main {
    public static void main(String[] args) {
        Sedan sedan = new Sedan("Toyota", "Camry", 2022);

        sedan.startEngine();
        sedan.accelerate();
        sedan.accelerate(100);
        sedan.accelerate(120, 10);
        sedan.stop();
        sedan.stopEngine();
    }
}
