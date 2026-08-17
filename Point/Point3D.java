class Point3D extends Point2D {

    private float z = 0.0f;

    // Constructor with x, y and z
    public Point3D(float x, float y, float z) {
        super(x, y);
        this.z = z;
    }

    // Default constructor
    public Point3D() {
        super();
    }

    // Get z
    public float getZ() {
        return z;
    }

    // Set z
    public void setZ(float z) {
        this.z = z;
    }

    // Set x, y and z
    public void setXYZ(float x, float y, float z) {
        setXY(x, y);
        this.z = z;
    }

    // Get x, y and z as array
    public float[] getXYZ() {
        return new float[] {getX(), getY(), z};
    }

    @Override
    public String toString() {
        return "(" + getX() + "," + getY() + "," + z + ")";
    }
}