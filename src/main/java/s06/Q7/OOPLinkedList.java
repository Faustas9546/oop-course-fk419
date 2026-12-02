package s06.Q7;

import java.util.ArrayList;
import java.util.Collections;

public class OOPLinkedList {
    protected OOPLinkedListElement head;

    public OOPLinkedList() {
        this.head = null;
    }

    public OOPLinkedList(OOPLinkedList original) {
        this.head = null;

        // James: Good; although there are slightly more performant ways of doing this
        OOPLinkedListElement temp = original.head;
        ArrayList<Integer> values = new ArrayList<>();

        while(temp != null) {
            values.add(temp.getValue());
            temp = temp.getNext();
        }
        Collections.reverse(values);

        for(Integer val : values) {
            this.add(val);
        }
    }

    public void add(int x) {
        OOPLinkedListElement a = new OOPLinkedListElement(x);
        a.setNext(head);
        head = a;
    }

    public void remove() {
        if(head != null) {
            head = head.getNext();
        }
    }

    public int getHeadValue() {
        return head.getValue();
    }

    public int obtainNthElement(int n) {
        OOPLinkedListElement temp = head;
        while(n > 1) {
            if(temp == null) {
                return -1; // doesnt exist
            }
            temp = temp.getNext();
            n--;
        }
        if(temp == null) {
            return -1; // doesnt exist
        }
        return temp.getValue();
    }

    public int length() {
        int sum = 0;
        OOPLinkedListElement temp = head;
        while(temp != null)
        {
            sum++;
            temp = temp.getNext();
        }
        return sum;
    }
}
