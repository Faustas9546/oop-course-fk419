package s07.Q2;

public final class Point implements Comparable<Point>{
    final int x, y, z;

    public Point(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    @Override 
    public int compareTo(Point a) {

        // James: Good
        int c1 =  Integer.compare(z, a.z);
        if(c1 != 0) {
            return c1;
        }
        int c2 = Integer.compare(y, a.y);
        if(c2 != 0) {
            return c2;
        }
        return Integer.compare(x, a.x);
    }

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public int getZ() {
        return z;
    }
}
