package quiz_1;

public class Cylinder extends Object3D {
    double radius;
    double height;

    public Cylinder(double radius, double height) {
        super(Shapes.CYLINDER);
        this.radius = radius;
        this.height = height;
    }

    @Override
    public double getVolume() {
        return Utility.PI * Math.pow(radius, 2) * height;
    }
    @Override
    public double getSurfaceArea() {
        return 2 * Utility.PI * Math.pow(radius, 2) + 2 * Math.PI * radius * height;
    }
}
