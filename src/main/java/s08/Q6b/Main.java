package s08.Q6b;

import java.util.ArrayList;
import java.util.List;

public class Main {
    @FunctionalInterface
    interface Predicate<T> {
        boolean test(T t);
    }

    static <T> List<T> filter(List<T> xs, Predicate<T> p) {
        List<T> out = new ArrayList<>();
        for (T x : xs) if (p.test(x)) out.add(x);
        return out;
    }

}
