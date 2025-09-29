package quiz_1;

public abstract class Object3D {
    private Shapes shapeName;
    public abstract double getVolume();
    public abstract double getSurfaceArea();

    public Object3D(Shapes shape) {
        this.shapeName = shape;
    }

    public String nameGetter() {
        if(shapeName == Shapes.CUBE) {
            return "CUBE";
        }
        else if(shapeName == Shapes.CUBOID) {
            return "CUBOID";
        }
        else if(shapeName == Shapes.CYLINDER) {
            return "CYLINDER";
        }
        else if(shapeName == Shapes.SPHERE) {
            return "SPHERE";
        }
        return "NOT A SHAPE";
    }
}
