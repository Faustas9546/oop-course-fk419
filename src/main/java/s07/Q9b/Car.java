package s07.Q9b;

public class Car{
    private final String manufacturer;
    private final int age;

    public Car(String manufacturer, int age) {
        this.manufacturer = manufacturer;
        this.age = age;
    }

    public String getManufacturer() { return manufacturer; }
    public int getAge() { return age; }
}