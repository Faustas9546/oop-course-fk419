package s08.Q2;

public interface OOPList<T> {
    void add(T x);

    void remove();

    T getHeadValue();

    T obtainNthElement(int n);

    int length();
}
