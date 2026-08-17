class Point2D {

    private float x = 0.0f;
    private float y = 0.0f;

    // Constructor with x and y
    public Point2D(float x, float y) {
        this.x = x;
        this.y = y;
    }

    // Default constructor
    public Point2D() {
    }

    // Get x
    public float getX() {
        return x;
    }

    // Set x
    public void setX(float x) {
        this.x = x;
    }

    // Get y
    public float getY() {
        return y;
    }

    // Set y
    public void setY(float y) {
        this.y = y;
    }

    // Set both x and y
    public void setXY(float x, float y) {
        this.x = x;
        this.y = y;
    }

    // Get both x and y as array
    public float[] getXY() {
        return new float[] {x, y};
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}