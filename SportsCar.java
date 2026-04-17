public class SportsCar extends Vehicle implements Automobile {
    public SportsCar(String make, String model, int year) {
        super(make, model, year);
    }

    @Override
    public void accelerate() {
        System.out.println("SportsCar accelerating.");
    }

    @Override
    public void stop() {
        System.out.println("SportsCar stopping.");
    }

    @Override
    public void gas() {
        System.out.println("SportsCar refueling.");
    }

    @Override
    public void turnLeft() {
        System.out.println("SportsCar turning left.");
    }

    @Override
    public void turnRight() {
        System.out.println("SportsCar turning right.");
    }
}
