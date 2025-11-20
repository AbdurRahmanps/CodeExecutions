package This_super;

class parent {
    int a;
    int b;

    public parent(int a, int b) {
        this.a = a;
        this.b = b;
    }
}

class Child extends parent {
    String name;
    String name1;

    public Child(String name, String name2, int a, int b) {
        super(a, b);
        this.name = name;
        this.name1 = name2;

        System.out.println(this.name + " " + this.name1);
        System.out.println(super.a + " " + super.b);
    }
}

public class Main {
    public static void main(String[] args) {
        Child child = new Child("name", "name2", 1, 2);
    }
}

