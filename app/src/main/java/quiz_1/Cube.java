package quiz_1;

public class Cube extends Object3D{
    double side;

    public Cube(double side) {
        super(Shapes.SPHERE);
        this.side = side;
    }
    @Override
    public double getVolume() {
        return Math.pow(side, 3);
    }
    @Override
    public double getSurfaceArea() {
        return 6 * Math.pow(side, 2);
    }
}
