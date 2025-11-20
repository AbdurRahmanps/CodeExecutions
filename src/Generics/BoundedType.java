package Generics;


class NumericBox<t extends Number> {
    t obj;
    public NumericBox(t obj) {
        this.obj = obj;
    }

    public t getObject() {
        return obj;
    }
}
public class BoundedType {
    public static void main(String[] args) {
        NumericBox<Integer> numericBox = new NumericBox<>(10);
        NumericBox<Double> numericBox2 = new NumericBox<>(10.6323324);
        System.out.println(numericBox.getObject());
        System.out.println(numericBox2.getObject());

       // NumericBox<String> numericBox3 = new NumericBox<String>("hello");
        // It will show this error Type parameter 'java.lang.String' is not within its bound; should extend 'java.lang.Number'
    }
}
