package FunctionalInterface;
import java.util.function.*;

public class Consumers {
    public static void main(String[] args) {
        Consumer<String> printer = str -> System.out.println("Printing: " + str);

        Consumer<String> wordLength = str -> {
            System.out.println("Word Length: " + str.length());
        };

        //Consumer Chaining
        printer.andThen(wordLength).accept("Hello");

        //Consumer on the primitive  Data Type

        IntConsumer intPrinter = x -> System.out.println("Int: " + x);
        DoubleConsumer doublePrinter = d -> System.out.println("Double: " + d);
        ObjIntConsumer<String> objInt = (name, score) ->
                System.out.println(name + "'s score: " + score);

        intPrinter.accept(5);
        doublePrinter.accept(3.14);
        objInt.accept("Rahman", 95); // here two arguments is passed first one is generic and second based reference tupe objIntConsumer so int value


        BiConsumer<String, Integer> greet = (name, age) ->
                System.out.println("Hello " + name + ", age: " + age);

        BiConsumer<String, Integer> status = (name, age) ->
                System.out.println(name + " is " + (age >= 18 ? "an adult" : "a minor"));

        BiConsumer<String, Integer> combined = greet.andThen(status);

        combined.accept("Rahman", 25);
        combined.accept("Alice", 15);


    }
}
