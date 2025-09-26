package geometry2d;
import exceptions.*;

public class Circle implements Figure {
    private double radius;
    
    public Circle(double radius) {
        if (radius < 0) throw new NegativeValueException("radius < 0");
        if (radius == 0) throw new ZeroValueException("radius = 0");
        this.radius = radius;
    }
    
    public double area() {
        return Math.PI * radius * radius;
    }
    
    public double perimeter() {
        return 2 * Math.PI * radius;
    }
    
    public String toString() {
        return String.format("Circle[r=%.1f]", radius);
    }
} 