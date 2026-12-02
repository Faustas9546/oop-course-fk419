package s05.Q9;

public class OOPArrayList implements OOPList {
    private int[] elements;
    private int size;

    public OOPArrayList() {
        elements = new int[10000];
        size = 0;
    }

    public int obtainNthElement(int n) {
        return elements[n-1];
    }

    public int length() {
        return size;
    }

    public void add(int x) {
        elements[size] = x;
        size++;
    }

    public void remove() {
        for(int i = 0; i<size-1; i++) {
            elements[i] = elements[i+1];
        }
        size--;
    }

    public int getHeadValue() {
        return elements[0];
    }
}   
