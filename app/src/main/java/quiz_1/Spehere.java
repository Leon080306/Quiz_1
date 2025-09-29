package quiz_1;

public class Spehere extends Object3D{
    double radius;

    public Spehere(double radius) {
        super(Shapes.SPHERE);
        this.radius = radius;
    }
    @Override
    public double getVolume() {
        return (4/3) * Utility.PI * Math.pow(radius, 3);
    }
    @Override
    public double getSurfaceArea() {
        return 4 * Utility.PI * Math.pow(radius, 2);
    }
}
