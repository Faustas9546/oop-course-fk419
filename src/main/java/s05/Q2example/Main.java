package s05.Q2example;

public class Main {
    public static void main (String[] args) {
        Vehicle vehicle1 = new Car();
        Vehicle vehicle2 = new Bicycle();

        vehicle1.TellHowManyWheels();
        vehicle2.TellHowManyWheels();
    }
}