package FunctionalInterface;

import java.util.function.*;

public class Suppliers {
    public static void main(String[] args) {

        // Supplier
        Supplier<String> greet = () -> "Hello people";
        System.out.println(greet.get());
        Supplier<Integer> square = () -> 2*2;
        System.out.println(square.get());

        IntSupplier intSupplier = () -> {
            int min = 1, max = 10;
            return (int) (Math.random() * (max - min + 1)) + min;
        };

        // LongSupplier - supplies a long value
        LongSupplier longSupplier = () -> {
            long timestamp = System.currentTimeMillis();
            return timestamp;
        };

        // DoubleSupplier - supplies a double value
        DoubleSupplier doubleSupplier = () -> {
            return Math.random() * 100.0; // Random double between 0 and 100
        };

        // BooleanSupplier - supplies a boolean value
        BooleanSupplier booleanSupplier = () -> {
            return Math.random() > 0.5; // true or false randomly
        };

        //Printing the supplied values
        System.out.println("Int value: " + intSupplier.getAsInt());
        System.out.println("Long value: " + longSupplier.getAsLong());
        System.out.println("Double value: " + doubleSupplier.getAsDouble());
        System.out.println("Boolean value: " + booleanSupplier.getAsBoolean());
    }
}
