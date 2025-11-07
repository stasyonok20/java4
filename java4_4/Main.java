public class Main {
    public static void main(String[] args) {
        Point p2d_1 = new Point(2, 4);
        Point p2d_2 = new Point(8, 10);
        
        System.out.println("Точка 1 (2D): " + p2d_1);
        System.out.println("Точка 2 (2D): " + p2d_2);
        
        Point midpoint2D = Point.findMidpoint(p2d_1, p2d_2);
        System.out.println("Середина отрезка (2D): " + midpoint2D); 
        
        Point3D p3d_1 = new Point3D(0, 5, 10);
        Point3D p3d_2 = new Point3D(10, 15, 20);
        
        System.out.println("Точка 1 (3D): " + p3d_1);
        System.out.println("Точка 2 (3D): " + p3d_2);
        
        Point3D midpoint3D = Point3D.findMidpoint(p3d_1, p3d_2);
        System.out.println("Середина отрезка (3D): " + midpoint3D);
        
    }
}