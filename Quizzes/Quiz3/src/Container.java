
//package main;  //delete before zipping
public class Container {
    private double height = 0.0;
    private double width = 0.0;
    private double length = 0.0;
    private double weight = 0.0;

    public Container() {
        height = 0.0;
    }
    public Container(double h, double w, double len, double wt) {
        setHeight(h);
        setWidth(w);
        setLength(len);
        setWeight(wt);
    }

    public double getHeight() { return height;}
    public double getWidth() { return width;}
    public double getLength() { return length;}
    public double getWeight() { return weight;}
    public void setHeight(double h) {
        if (h > 0.0) height = h;
    }
    public void setWidth(double w) {
        if (w > 0.0) width = w;
    }
    public void setLength(double len) {
        if (len > 0.0) length = len;
    }

    public void setWeight(double wt) {
        if (wt > 0.0) weight = wt;
    }
    @Override
    public boolean equals(Object other) {
        if (other == null) return false;
        if (other == this) return true;
        if (other instanceof Container) {
            Container c = (Container) other;
            if ((Math.abs(c.height - height) < 0.001) &&
                    (Math.abs(c.width - width) < 0.001) &&
                    (Math.abs(c.length - length) < 0.001))
                return true;
        }
        return false;
    }

    @Override
    public String toString() {
        String result = "";
        result += width + " wide, " + length + " long, " + height + " high";
        return result;
    }

}
