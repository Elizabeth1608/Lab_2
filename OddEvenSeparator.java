import java.util.ArrayList;
import java.util.List;

public class OddEvenSeparator {

    private List<Integer> evenNumbers;
    private List<Integer> oddNumbers;

    public OddEvenSeparator() {
        evenNumbers = new ArrayList<>();
        oddNumbers = new ArrayList<>();
    }

    public void addNumber(int number) {
        if (number % 2 == 0) {
            evenNumbers.add(number);
        } else {
            oddNumbers.add(number);
        }
    }

    public void even() {
        System.out.println("Четные числа: " + evenNumbers);
    }

    public void odd() {
        System.out.println("Нечетные числа: " + oddNumbers);
    }

    
    public static void main(String[] args) {
        OddEvenSeparator separator = new OddEvenSeparator();
        
        System.out.println("=== Тест разделителя четных/нечетных чисел ===");
        
        separator.addNumber(1);
        separator.addNumber(2);
        separator.addNumber(3);
        separator.addNumber(4);
        separator.addNumber(5);
        separator.addNumber(6);
        separator.addNumber(7);
        separator.addNumber(8);
        
        separator.even(); 
        separator.odd();   
        
        System.out.println("\n=== Добавляем еще чисел ===");
        separator.addNumber(10);
        separator.addNumber(11);
        separator.addNumber(12);
        
        separator.even();  
        separator.odd();   
    }
}
