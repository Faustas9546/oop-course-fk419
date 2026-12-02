package s08.Q3c;

public class Main {
    public record Range<T extends Comparable<? super T>> (T lo, T hi) {
        public boolean contains(T x) {
            if(lo.compareTo(x) <= 0 && hi.compareTo(x) >= 0) {
                return true;
            }
            return false;
        }
    }
}
