public class Main {

    public static void main(String[] args) {

        // Point2D object
        Point2D p1 = new Point2D(10.0f, 20.0f);

        System.out.println("----- POINT 2D -----");

        System.out.println("X = " + p1.getX());
        System.out.println("Y = " + p1.getY());

        System.out.println("Point = " + p1);

        float[] xy = p1.getXY();

        System.out.println("XY Array:");
        System.out.println("X = " + xy[0]);
        System.out.println("Y = " + xy[1]);

        System.out.println();


        // Point3D object
        Point3D p2 = new Point3D(10.0f, 20.0f, 30.0f);

        System.out.println("----- POINT 3D -----");

        System.out.println("X = " + p2.getX());
        System.out.println("Y = " + p2.getY());
        System.out.println("Z = " + p2.getZ());

        System.out.println("Point = " + p2);

        float[] xyz = p2.getXYZ();

        System.out.println("XYZ Array:");
        System.out.println("X = " + xyz[0]);
        System.out.println("Y = " + xyz[1]);
        System.out.println("Z = " + xyz[2]);
    }
}