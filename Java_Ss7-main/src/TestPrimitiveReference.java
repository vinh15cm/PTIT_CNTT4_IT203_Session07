//bt2
class Learner {
    String name;

    public Learner(String name) {
        this.name = name;
    }
}

public class TestPrimitiveReference {
    public static void main(String[] args) {

        int a = 10;
        int b = a;
        a = 20;

        System.out.println("Primitive:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        Learner l1 = new Learner("An");
        Learner l2 = l1;

        l2.name = "Binh";

        System.out.println("\nReference:");
        System.out.println("l1.name = " + l1.name);
        System.out.println("l2.name = " + l2.name);
    }
}
