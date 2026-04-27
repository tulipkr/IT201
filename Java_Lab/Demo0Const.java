public class Demo0Const {
    int x;
    Demo0Const() {
        x = 10;
    }

    void display() {
        System.out.println("Value of x: " + x);
    }
    public static void main(String[] args) {
        Demo0Const d = new Demo0Const();
        d.display();
    }
}
