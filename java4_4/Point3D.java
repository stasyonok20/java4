public class Point3D extends Point {
    private int z;

    public Point3D() {
        super(); 
        this.z = 0;
    }

    public Point3D(int x, int y, int z) {
        super(x, y); 
        this.z = z;
    }

    public int getZ() {
        return z;
    }

    public void setLocation(int x, int y, int z) {
        super.setLocation(x, y);
        this.z = z;
    }


    public void setLocation(int x, int y) {
        super.setLocation(x, y);
        this.z = 0;
    }

    public String toString() {
        return "(" + getX() + "," + getY() + "," + this.z + ")";
    }
    
    public double distance(Point3D another) {
        int dx = this.getX() - another.getX();
        int dy = this.getY() - another.getY();
        int dz = this.z - another.z;
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    public double distanceFromOrigin() {
        return distance(new Point3D(0, 0, 0));
    }

    public boolean isInBox(Point3D corner1, Point3D corner2) {
        int minX = Math.min(corner1.getX(), corner2.getX());
        int maxX = Math.max(corner1.getX(), corner2.getX());
        int minY = Math.min(corner1.getY(), corner2.getY());
        int maxY = Math.max(corner1.getY(), corner2.getY());
        int minZ = Math.min(corner1.getZ(), corner2.getZ());
        int maxZ = Math.max(corner1.getZ(), corner2.getZ());

        return this.getX() >= minX && this.getX() <= maxX &&
               this.getY() >= minY && this.getY() <= maxY &&
               this.z >= minZ && this.z <= maxZ;
    }

    public boolean isInSphere(Point3D center, int radius) {
        return this.distance(center) <= radius;
    }

        public static Point3D findMidpoint(Point3D p1, Point3D p2) {
        int midX = (p1.getX() + p2.getX()) / 2;
        int midY = (p1.getY() + p2.getY()) / 2;
        int midZ = (p1.getZ() + p2.getZ()) / 2;

        return new Point3D(midX, midY, midZ);
    }
}