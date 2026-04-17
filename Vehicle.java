public abstract class Vehicle {
    private String makeName;
    private String modelName;
    private int yearOfManufacture;

    public Vehicle(String make, String model, int year) {
        this.makeName = make;
        this.modelName = model;
        this.yearOfManufacture = year;
    }

    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();
}
