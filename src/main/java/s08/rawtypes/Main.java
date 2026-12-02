package s08.rawtypes;

import java.util.List;

public class Main {
    public static void main(String[] Args) {
        Inventory inv = new Inventory();
        List li = inv.getItems();

        // James: Yes.
        li.add(123);
        String whatIsFirst = inv.first();
    }
}
