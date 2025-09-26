import exceptions.NegativeValueException;
import exceptions.ZeroValueException;
import geometry2d.Circle;
import geometry2d.Rectangle;
import geometry3d.Cylinder;

public class Test3 {
    public static void main(String[] args) {
        // Работает
        Cylinder c = new Cylinder(new Circle(2), 5);
        System.out.println(c + " vol=" + c.volume());
        
        // Исключения
        try { new Circle(-1); } 
        catch (NegativeValueException e) { System.out.println("Caught: " + e.getMessage()); }
        
        try { new Rectangle(3, 0); } 
        catch (ZeroValueException e) { System.out.println("Caught: " + e.getMessage()); }
        
        try { new Cylinder(new Circle(1), -2); } 
        catch (NegativeValueException e) { System.out.println("Caught: " + e.getMessage()); }
    }
}
