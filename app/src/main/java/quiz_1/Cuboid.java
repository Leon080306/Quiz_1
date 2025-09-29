package quiz_1;

public class Cuboid extends Object3D {
    double length;
    double width;
    double height;

    public Cuboid(double length, double width, double height) {
        super(Shapes.CUBOID);
        this.length = length;
        this.width = width;
        this.height = height;
    }

    @Override
    public double getVolume() {
        return length * width * height;
    }
    @Override
    public double getSurfaceArea() {
        return 2 * (length * width + width * height + length * height);
    }
}
