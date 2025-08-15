// Pranav Elavarthi
// rzg8qh@virginia.edu

public class Box extends Container{
    // Instance Field
    private String material;

    // Constructors
    public Box() {
        super(0.0, 0.0, 0.0, 0.0);
        material = "";
    }
    public Box (String s) {
        super(0.0, 0.0, 0.0, 0.0);
        material = s;
    }
    public Box(double x, double y, double width, double height, String mat) {
        super(x, y, width, height);
        material = mat;
    }

    // Methods
    public String getMaterial() {
        return material;
    }
    public void setMaterial(String material) {
        if (material.equalsIgnoreCase("cardboard") || material.equalsIgnoreCase("metal") || material.equalsIgnoreCase("plastic")) {
            this.material = material;
        }
    }
    public String toString() {
        return "Box is " + super.getWeight() + " wide, " + super.getLength() + " long, " + super.getHeight() + " high and made of " + material;
    }
    // Checks if o is null, is a Box type, and then compares values for width, height, and length
    public boolean equals(Object o) {
        if (o == null){
            return false;
        }
        if (o instanceof Box == false){
            return false;
        }
        Box b = (Box) o;
        if (b.getWidth() == super.getWidth() && b.getHeight() == super.getHeight() && b.getLength()==super.getLength()){
            String bMat = b.getMaterial();
            if (material.equals(bMat)) {
                return true;
            }
        }
        return false;
    }
    // Calculates volume by multiplying width, height, and length
    public double volume() {
        return getWidth() * getHeight() * getLength();
    }
    // Checks to see if width, length, height, and weight are smaler
    public boolean fit(Container other) {
        if (other.getWidth() > super.getWidth() && other.getHeight() > super.getHeight() && other.getLength() > super.getLength() && other.getWeight() > super.getWeight()) {
            return true;
        }
        return false;
    }
}
