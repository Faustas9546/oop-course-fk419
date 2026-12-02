package s08.Q2;

public class OOPLinkedList<T> implements OOPList<T> {
    protected OOPLinkedListElement<T> head;

    public OOPLinkedList() {
        this.head = null;
    }

    public void add(T x) {
        OOPLinkedListElement<T> a = new OOPLinkedListElement<T>(x);
        a.setNext(head);
        head = a;
    }

    public void remove() {
        if(head != null) {
            head = head.getNext();
        }
    }

    public T getHeadValue() {
        return head.getValue();
    }

    public T obtainNthElement(int n) {
        OOPLinkedListElement<T> temp = head;
        while(n > 1) {
            if(temp == null) {
                return null; // doesnt exist
            }
            temp = temp.getNext();
            n--;
        }
        if(temp == null) {
            return null; // doesnt exist
        }
        return temp.getValue();
    }

    public int length() {
        int sum = 0;
        OOPLinkedListElement<T> temp = head;
        while(temp != null)
        {
            sum++;
            temp = temp.getNext();
        }
        return sum;
    }
}
