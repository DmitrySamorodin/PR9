public class SimpleCircle {
    private double radius;

    public SimpleCircle() {
        this.radius = 1.0;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
}