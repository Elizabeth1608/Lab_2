public class Balance {

    private int leftWeight;
    private int rightWeight;
    
    public Balance() {
        leftWeight = 0;
        rightWeight = 0;
    }
    
    public void addRight(int weight) {
        rightWeight += weight;
    }
    
    public void addLeft(int weight) {
        leftWeight += weight;
    }
    
    public void result() {
        if (leftWeight == rightWeight) {
            System.out.println("=");
        } else if (rightWeight > leftWeight) {
            System.out.println("R");
        } else {
            System.out.println("L");
        }
    }
    
    public static void main(String[] args) {
        Balance balance = new Balance();
        
        System.out.println("Тест 1: Равный вес");
        balance.addLeft(10);
        balance.addRight(10);
        balance.result(); // =
        
        System.out.println("Тест 2: Правая тяжелее");
        balance.addRight(5);
        balance.result(); // R
        
        System.out.println("Тест 3: Левая тяжелее");
        balance.addLeft(10);
        balance.result(); // L
    }
}
