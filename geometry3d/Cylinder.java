package geometry3d;

import geometry2d.Figure;
import exceptions.*;

public class Cylinder {
     private Figure base;
    private double height;
    
    public Cylinder(Figure base, double height) {
        if (height < 0) throw new NegativeValueException("height < 0");
        if (height == 0) throw new ZeroValueException("height = 0");
        this.base = base;
        this.height = height;
    }
    
    public double volume() {
        return base.area() * height;
    }
    
    public String toString() {
        return String.format("Cylinder[%s, h=%.1f]", base, height);
    }
}
