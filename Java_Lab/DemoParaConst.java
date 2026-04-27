public class DemoParaConst {
    int x;
    DemoParaConst(int a) {
        x = a;
    }

    void display() {
        System.out.println("Value of x: " + x);
    }

    public static void main(String[] args) {
        DemoParaConst d = new DemoParaConst(25);
        d.display();
    }
}
