public class Main {
    public static void main(String[] args) {

        Point3D p1 = new Point3D(1, 2, 3);
        System.out.println("Создана точка p1: " + p1);

        System.out.println("Метод toString(): " + p1.toString());

        System.out.printf("Расстояние от p1 до (0,0,0): %.2f\n", p1.distanceFromOrigin());

        System.out.println("Начальное положение p1: " + p1);
        p1.setLocation(5, 6);
        System.out.println("Положение p1 после setLocation(5, 6): " + p1);

        p1.setLocation(5, 6, 7);
        System.out.println("Положение p1 после setLocation(5, 6, 7): " + p1);
        
        Point3D boxCorner1 = new Point3D(0, 0, 0);
        Point3D boxCorner2 = new Point3D(10, 10, 10);
        Point3D pointInBox = new Point3D(5, 5, 5);
        Point3D pointOutsideBox = new Point3D(11, 5, 5);

        System.out.println("Точка " + pointInBox + " находится в параллелепипеде? " + pointInBox.isInBox(boxCorner1, boxCorner2)); 
        System.out.println("Точка " + pointOutsideBox + " находится в параллелепипеде? " + pointOutsideBox.isInBox(boxCorner1, boxCorner2)); // false

        Point3D sphereCenter = new Point3D(0, 0, 0);
        int radius = 10;
        Point3D pointInSphere = new Point3D(5, 5, 5);
        Point3D pointOutsideSphere = new Point3D(9, 9, 9);
        
        System.out.println("Точка " + pointInSphere + " находится в сфере? " + pointInSphere.isInSphere(sphereCenter, radius)); // true
        System.out.println("Точка " + pointOutsideSphere + " находится в сфере? " + pointOutsideSphere.isInSphere(sphereCenter, radius)); // false
    }
}