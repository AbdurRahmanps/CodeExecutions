package Generics;


interface Container<T> {
    void add(T item);
    T get(int index);
}

// Implement the generic interface with a specific type
class StringContainer implements Container<String> {
    private String[] items = new String[10];
    private int count = 0;

    @Override
    public void add(String item) {
        items[count++] = item;
    }

    @Override
    public String get(int index) {
        return items[index];
    }
}

// Another implementation with Integer
class IntegerContainer implements Container<Integer> {
    private Integer[] items = new Integer[10];
    private int count = 0;

    @Override
    public void add(Integer item) {
        items[count++] = item;
    }

    @Override
    public Integer get(int index) {
        return items[index];
    }
}

public class GenericInterface {
    // Define a generic interface
    public static void main(String[] args) {
        Container<String> stringBox = new StringContainer();
        stringBox.add("Hello");
        stringBox.add("World");

        System.out.println(stringBox.get(0)); // Output: Hello
        System.out.println(stringBox.get(1)); // Output: World

        Container<Integer> intBox = new IntegerContainer();
        intBox.add(100);
        intBox.add(200);

        System.out.println(intBox.get(0)); // Output: 100
        System.out.println(intBox.get(1)); // Output: 200
    }


}
