package s08.rawtypesCorrected;

import java.util.ArrayList;
import java.util.List;

/** Section 8: the class from the raw types question. */
public class Inventory<T> {
    private List<T> items = new ArrayList<T>();           // raw type

    public void add(T item) {
        items.add(item);
    }

    public T first() {
        return items.get(0);
    }

    public List<T> getItems() {                         // raw type leaks out
        return items;
    }
}
