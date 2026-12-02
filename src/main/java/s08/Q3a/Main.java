package s08.Q3a;

import java.util.List;

public class Main {
    // James: Yes, and nice use of super in the generic type bound.
    static <T extends Comparable<? super T>> boolean isSorted(List<T> xs) {
        for (int i = 0; i<xs.size()-1; i++) {
            if(xs.get(i).compareTo(xs.get(i+1)) > 0) {
                return false;
            }
        }
        return true;
    }
}
