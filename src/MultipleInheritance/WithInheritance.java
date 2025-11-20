package MultipleInheritance;


interface As {
    default void greet()
    {
        System.out.println("Hello A");
    }
}
interface Bs {
    default void greet()
    {
        System.out.println("Hello B");
    }

}

class Cs implements As, Bs {
    public void greet() {
        As.super.greet();  // explicitly choose A's method
        Bs.super.greet();  // explicitly choose B's method
        System.out.println("Hello C");
    }
}

public class WithInheritance {
    public static void main(String[] args) {
        Cs c = new Cs();
        c.greet();
    }
}
