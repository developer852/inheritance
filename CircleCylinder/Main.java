public class Main {

    public static void main(String[] args) {

        Circle c1 = new Circle();

        System.out.println("----- CIRCLE -----");

        System.out.println("Radius = " + c1.getRadius());
        System.out.println("Color  = " + c1.getColor());
        System.out.println("Area   = " + c1.getArea());

        System.out.println(c1);

        System.out.println();

        Cylinder cy1 = new Cylinder(5, 10, "blue");

        System.out.println("----- CYLINDER -----");

        System.out.println("Radius = " + cy1.getRadius());
        System.out.println("Color  = " + cy1.getColor());
        System.out.println("Height = " + cy1.getHeight());
        System.out.println("Area   = " + cy1.getArea());
        System.out.println("Volume = " + cy1.getVolume());

        System.out.println(cy1);
    }
}