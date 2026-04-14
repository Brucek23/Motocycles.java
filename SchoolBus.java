public class SchoolBus extends Bus {
    private String schoolName;

    public SchoolBus(String make, String model, int year, String schoolName) {
        super(make, model, year, 50);
        this.schoolName = schoolName;
    }

    @Override
    public void accelerate() {
        System.out.println("SchoolBus for " + schoolName + " accelerates carefully.");
    }
}
