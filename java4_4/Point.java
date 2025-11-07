public class Point {
    private int x;
    private int y;

    public Point() {
        this(0, 0);
    }

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setLocation(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public String toString() {
        return "(" + x + "," + y + ")";
    }

    public double distance(Point another) {
        int dx = this.x - another.x;
        int dy = this.y - another.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
    
    public double distanceFromOrigin() {
        return distance(new Point(0, 0));
    }

    public boolean isInRectangle(Point topLeft, Point bottomRight) {
        int minX = Math.min(topLeft.getX(), bottomRight.getX());
        int maxX = Math.max(topLeft.getX(), bottomRight.getX());
        int minY = Math.min(topLeft.getY(), bottomRight.getY());
        int maxY = Math.max(topLeft.getY(), bottomRight.getY());

        return this.x >= minX && this.x <= maxX && this.y >= minY && this.y <= maxY;
    }

    public boolean isInCircle(Point center, int radius) {
        return this.distance(center) <= radius;
    }

        public static Point findMidpoint(Point p1, Point p2) {
        int midX = (p1.getX() + p2.getX()) / 2;
        int midY = (p1.getY() + p2.getY()) / 2;
        
        return new Point(midX, midY);
    }
}