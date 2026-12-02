package s06.Q10;

public class MyClass implements Cloneable{
    private String mName;
    private int[] mData;

    // Copy constructor
    public MyClass(MyClass toCopy) {
        this.mName = toCopy.mName;

        this.mData = new int[toCopy.mData.length];
        for(int i = 0; i<toCopy.mData.length; i++) {
            this.mData[i] = toCopy.mData[i];
        }
    }

    // James: This works, but is not really what the question was asking for.
    // Will discuss in supervision
    @Override 
    public Object clone() {
        return new MyClass(this);
    }
}
