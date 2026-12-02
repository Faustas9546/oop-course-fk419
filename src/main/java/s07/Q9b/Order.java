package s07.Q9b;

import java.util.Comparator;

public class Order implements Comparator<Car> {
    public int compare(Car a, Car b) {
        int c1 = a.getManufacturer().compareTo(b.getManufacturer());
        if(c1 != 0) {
            return c1;
        }
        return Integer.compare(a.getAge(), b.getAge());
    }
}
