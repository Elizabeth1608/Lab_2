class Button {
    private int clickCount;
    
    public Button() {
        this.clickCount = 0;
    }
    
    public void click() {
        clickCount++;
        System.out.println("Количество нажатий: " + clickCount);
    }
    
    public int getClickCount() {
        return clickCount;
    }
}

public class Main {
    public static void main(String[] args) {
        Button myButton = new Button();
        myButton.click();
        myButton.click();
        myButton.click();
    }
}