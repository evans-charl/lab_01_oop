public class Main {
    public static void main(String[] args) {

        Sedan mySedan = new Sedan("Toyota", "Camry", 2020);

        // Overriding (method from Vehicle)
        mySedan.accelerate();

        // Overloading (same method name, different parameter)
        mySedan.accelerate(120);

        mySedan.stop();
        mySedan.gas();
    }
}
