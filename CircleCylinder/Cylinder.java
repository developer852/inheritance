class Cylinder extends Circle {

    private double height = 1.0;

    // Default constructor
    public Cylinder() {
        super();
    }

    // Constructor with radius
    public Cylinder(double radius) {
        super(radius);
    }

    // Constructor with radius and height
    public Cylinder(double radius, double height) {
        super(radius);
        this.height = height;
    }

    // Constructor with radius, height and color
    public Cylinder(double radius, double height, String color) {
        super(radius, color);
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getVolume() {
        return getArea() * height;
    }

    @Override
    public String toString() {
        return "Cylinder[radius=" + getRadius()+ ",color=" + getColor()+ ",height=" + height + "]";
    }
}