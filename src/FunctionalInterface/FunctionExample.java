package FunctionalInterface;

import java.util.function.*;
import java.util.*;

public class FunctionExample {
    public static void main(String[] args) {


        //Function
        Function<String, Integer> lengthFunc = str -> str.length();
        System.out.println(lengthFunc.apply("Hello"));
        System.out.println(lengthFunc.apply("Java"));

        // Using andThen
        Function<Integer, Integer> square = x -> x * x;
        Function<Integer, String> toString = x -> "Result: " + x;

        Function<Integer, String> squareThenString = square.andThen(toString);
        System.out.println(squareThenString.apply(5)); // Result: 25 as a String


        //Compose()

        Function<String, Integer> parse = str -> Integer.parseInt(str);
        Function<Integer, Integer> cube = x -> x * x * x;

        Function<String, Integer> parseThenSquare = cube.compose(parse);
        System.out.println(parseThenSquare.apply("6")); // 216

        //Identity()

        Function<String, String> identity = Function.identity();
        System.out.println(identity.apply("Hello")); // Hello


        //Bifunction It accepts two inputs and return R type result.
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println(add.apply(5, 3)); // 8


        //Primtive Types

        // IntFunction<R> → int(input) to R type(return)
        IntFunction<String> intToString = i -> "Value: " + i;
        System.out.println(intToString.apply(5));

        // LongFunction<R> → long(input) to R type (return)
        LongFunction<String> longToString = l -> "Long: " + l;
        System.out.println(longToString.apply(123456789L));

        // DoubleFunction<R> → double(input) to R type.
        DoubleFunction<String> doubleToString = d -> "Double: " + d;
        System.out.println(doubleToString.apply(3.14));

        // ToIntFunction<T> → String to int (length)
        ToIntFunction<String> stringToInt = s -> s.length();
        System.out.println("Length: " + stringToInt.applyAsInt("Hello"));

        // ToLongFunction<T> → String to long (hashcode as long)
        ToLongFunction<String> stringToLong = s -> (long) s.hashCode();
        System.out.println("Hash as long: " + stringToLong.applyAsLong("Hello"));




    }
}
