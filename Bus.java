public class Bus extends Vehicle {
    public Bus(String make, String model, int year) {
        super(make, model, year);
    }

    @Override
    public void accelerate() {
        System.out.println("Bus accelerating.");
    }

    @Override
    public void stop() {
        System.out.println("Bus stopping.");
    }

    @Override
    public void gas() {
        System.out.println("Bus refueling.");
    }
}
