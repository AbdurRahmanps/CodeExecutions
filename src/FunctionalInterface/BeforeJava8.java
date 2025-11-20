package FunctionalInterface;

interface Calculator {
    int add(int a, int b);
}

interface  Calculator2 {
    int sub(int a, int b);
}
public class BeforeJava8 {
    public static void main(String[] args) {
        Calculator cal = new Calculator() {
            @Override
            public int add(int a, int b) {
                return a+b;
            }
        };
        System.out.println(cal.add(6,9));

        Calculator2 cal2 = (a,b) -> a-b;
        System.out.println(cal2.sub(6,9));
        }
    }


