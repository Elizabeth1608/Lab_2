import geometry2d.*;
import geometry3d.*;

public class Test2 {
    public static void main(String[] args) {
        Cylinder cyl1 = new Cylinder(new Circle(2), 5);
        Cylinder cyl2 = new Cylinder(new Rectangle(3, 4), 6);
        
        System.out.println(cyl1 + " volume=" + cyl1.volume());
        System.out.println(cyl2 + " volume=" + cyl2.volume());
    }
}