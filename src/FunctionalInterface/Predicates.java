package FunctionalInterface;

import java.util.function.*;

public class Predicates {
    public static void main(String[] args) {

        // Passing Type T argument and expects a boolean result as a return.
        Predicate<Integer> isEvenInt = n -> n % 2 == 0;
        System.out.println(isEvenInt.test(4)); // true
        System.out.println(isEvenInt.test(7)); // false


        // Predicate to check if a number is positive
        Predicate<Integer> isPositive = n -> n > 0;

        // Predicate to check if a number is even
        Predicate<Integer> isEven = n -> n % 2 == 0;

        // Predicate using isEqual to check if number is exactly 10
        Predicate<Integer> isTen = Predicate.isEqual(10);

        int[] numbers = {-5, 0, 2, 5, 10};

        for (int num : numbers) {
            // Logical AND: number must be positive AND even
            boolean positiveAndEven = isPositive.and(isEven).test(num);

            // Logical OR: number is negative OR exactly 10
            boolean negativeOrTen = isPositive.negate().or(isTen).test(num);

            // Logical NOT: negate isPositive
            boolean notPositive = isPositive.negate().test(num);

            System.out.println("Number: " + num);
            System.out.println("  Positive AND Even: " + positiveAndEven);
            System.out.println("  Negative OR Ten: " + negativeOrTen);
            System.out.println("  Not Positive: " + notPositive);
            System.out.println("---------------------------");
        }

        BiPredicate<String, Integer> lengthCheck = (s, len) -> s.length() == len;
        System.out.println(lengthCheck.test("Hello", 5)); // true
    }
}
