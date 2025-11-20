package StreamsExample;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class TerminalOperations {

        public static void main(String[] args) {
            // Consumptions returns nothing
            List<String> names = Arrays.asList("Abdur", "Ragav", "Shahid", "Yashwanth");

            System.out.println("=== Using Iterator ===");
            Iterator<String> it = names.iterator();
            while (it.hasNext()) {
                System.out.println(it.next());
            }

            System.out.println("\n=== Using forEach (Stream) ===");
            names.stream()
                    .forEach(System.out::println);
            // Keeps order for sequential stream

            System.out.println("\n=== Using forEach (Parallel Stream) ===");
            names.parallelStream()
                    .forEach(System.out::println);
            // ORDER NOT GUARANTEED

            System.out.println("\n=== Using forEachOrdered (Parallel Stream) ===");
            names.parallelStream()
                    .forEachOrdered(System.out::println);
            // GUARANTEES ORIGINAL ORDER


            //---------------------------------------------------------------

            // Reduce
            Stream<Integer> numbers = Stream.of(1, 2, 3, 4, 5);

            // Using reduce with identity
            int sum = numbers.reduce(0, (a, b) -> a + b);
            System.out.println("Sum: " + sum);

            // Using reduce without identity -> returns Optional
            Optional<Integer> max = Stream.of(1, 3, 2, 5, 4)
                    .reduce(Integer::max);
            max.ifPresent(m -> System.out.println("Max: " + m));


            // ---------------------------------------------------------------

            // Collector
            List<String> students = Arrays.asList("Alice", "Bob", "Charlie");
            String result = students.stream()
                    .collect(Collectors.joining(", "));
            System.out.println(result);


            //Searching and find max

            List<Integer> arrays = Arrays.asList(10, 5, 30, 2);

            Optional<Integer> min = arrays.stream().min(Integer::compareTo);
            min.ifPresent(System.out::println); // Output: 2
            Optional<Integer> maxi= arrays.stream().max(Integer::compareTo);
            maxi.ifPresent(System.out::println); // Output: 30


            //FindFirst()
            Optional<String> first = names.stream().findFirst();
            first.ifPresent(System.out::println);

            //FindAny()
            Optional<String>  any = names.stream().findAny();
            any.ifPresent(System.out::println);

            //----------------------------------------------

            //Matching

            boolean hasEven = numbers
                    .anyMatch(n -> n % 2 == 0);

            boolean allPositive = numbers
                    .allMatch(n -> n > 0);

            boolean noneNegative = numbers
                    .noneMatch(n -> n < 0);

            System.out.println(noneNegative); // true (no negative numbers)
            System.out.println(hasEven); // true (2 is even)
            System.out.println(allPositive);


            //count
            long countValue = numbers.count();

            //to array()
            String[] arr = names.stream().toArray(String[]::new);
            System.out.println(Arrays.toString(arr));

            //sum
            int total = IntStream.of(1, 2, 3, 4).sum();
            System.out.println(total); // 10

            //average
            OptionalDouble avg = IntStream.of(1, 2, 3, 4).average();
            avg.ifPresent(System.out::println); // 2.5



        }
    }


