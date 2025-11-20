package StreamsExample;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsExmple {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Map operation
        List<Integer> modifiedList = list.stream()
                .map(n -> n*n)
                        .toList();
        System.out.println(modifiedList);

        // Filter operation
        List<String> names = Arrays.asList("Alice", "bob", "Carol", "dave");
        List<String> result = names.stream()
                .filter(s -> Character.isUpperCase(s.charAt(0)))
                .toList();

        // sort()
        List<Integer> numberList = Arrays.asList(9, 8, 7, 6,5,4,3);
        List<Integer> sortedNumber = numberList.stream().sorted().toList();
        System.out.println(sortedNumber);

        //FlatMap

        List<List<Integer>> numbers = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4),
                Arrays.asList(5, 6)
        );

        List<Integer> flatList =
                numbers.stream()
                        .flatMap(lists -> lists.stream()).map(n -> n*n)
                        .toList();

        System.out.println(flatList);


        //Distinct
        List<Integer> number = Arrays.asList(1,2,2,3,3,3,4,5,5);

        number.stream()
                .distinct()
                .forEach(System.out::println);


        //Limit
        Stream.of(10, 20, 30, 40, 50)
                .limit(3)
                .forEach(System.out::println);

    }
}
