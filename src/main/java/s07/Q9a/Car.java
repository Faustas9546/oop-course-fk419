package s07.Q9a;

public class Car implements Comparable<Car>{
    private final String manufacturer;
    private final int age;

    public Car(String manufacturer, int age) {
        this.manufacturer = manufacturer;
        this.age = age;
    }

    @Override 
    public int compareTo(Car other) {
        return manufacturer.compareTo(other.manufacturer);
    }

    public String getManufacturer() { return manufacturer; }
    public int getAge() { return age; }
}