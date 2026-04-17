public class Sedan extends Vehicle implements Automobile {
    public Sedan(String make, String model, int year) {
        super(make, model, year);
    }

    @Override
    public void accelerate() {
        System.out.println("Sedan accelerating.");
    }

    public void accelerate(int speed) {
        System.out.println("Sedan accelerating to " + speed + " km/h.");
    }

    @Override
    public void stop() {
        System.out.println("Sedan stopping.");
    }

    @Override
    public void gas() {
        System.out.println("Sedan refueling.");
    }

    @Override
    public void turnLeft() {
        System.out.println("Sedan turning left.");
    }

    @Override
    public void turnRight() {
        System.out.println("Sedan turning right.");
    }
}
