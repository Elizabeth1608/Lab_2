import geometry2d.*;

public class Test {
     public static void main(String[] args) {
        Figure circle = new Circle(5);
        Figure rect = new Rectangle(4, 6);
        
        System.out.println(circle);
        System.out.println("Area: " + circle.area());
        System.out.println("Perimeter: " + circle.perimeter());
        
        System.out.println();
        
        System.out.println(rect);
        System.out.println("Area: " + rect.area());
        System.out.println("Perimeter: " + rect.perimeter());
    }
}
// Первый тест под буквой а в 6 задании