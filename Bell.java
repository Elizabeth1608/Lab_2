public class Bell {

    private boolean isDing = true;
    
    public void sound() {
        if (isDing) {
            System.out.println("ding");
        } else {
            System.out.println("dong");
        }
        isDing = !isDing;
    }
    
    public static void main(String[] args) {
        Bell bell = new Bell();
        
        System.out.println("Звон колокола:");
        for (int i = 0; i < 6; i++) {
            bell.sound();
        }
    }
}
