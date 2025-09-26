package geometry2d;
import exceptions.*;

public class Rectangle implements Figure {
    private double width, height;
    
   public Rectangle(double width, double height) {
        if (width < 0 || height < 0) throw new NegativeValueException("sides < 0");
        if (width == 0 || height == 0) throw new ZeroValueException("sides = 0");
        this.width = width;
        this.height = height;
    }
    
    public double area() {
        return width * height;
    }
    
    public double perimeter() {
        return 2 * (width + height);
    }
    
    public String toString() {
        return String.format("Rectangle[%.1fx%.1f]", width, height);
    }
}