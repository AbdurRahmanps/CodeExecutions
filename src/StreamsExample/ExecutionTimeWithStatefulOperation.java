package StreamsExample;
import java.util.*;
import java.util.stream.Collectors;

public class ExecutionTimeWithStatefulOperation {

        public static void main(String[] args) {

            int[] sizes = {10_000, 100_000, 500_000,100_000_0};

            for (int size : sizes) {
                System.out.println("\nInput size: " + size);
                List<String> randomStrings = generateRandomStrings(size);

                long startTime = System.currentTimeMillis();
                Set<String> seen = new HashSet<>();
                List<String> forLoopResult = new ArrayList<>();
                for (String s : randomStrings) {
                    String transformed = s.toUpperCase();
                    transformed = transformed.toLowerCase();
                    if (transformed.length() > 5 && seen.add(transformed)) {
                        forLoopResult.add(transformed);
                    }
                }
                Collections.sort(forLoopResult); // stateful sort
                long endTime = System.currentTimeMillis();
                System.out.println("For Loop with stateful operation time: " + (endTime - startTime) + " ms");

                // Sequential Stream with stateful intermediate operation (distinct + sorted)
                startTime = System.currentTimeMillis();
                List<String> streamResult = randomStrings.stream()
                        .map(String::toUpperCase)
                        .map(String::toLowerCase)
                        .filter(s -> s.length() > 5)
                        .distinct()     // stateful operation
                        .sorted()       // stateful operation
                        .collect(Collectors.toList());
                endTime = System.currentTimeMillis();
                System.out.println("Sequential Stream with stateful ops time: " + (endTime - startTime) + " ms");

                // Parallel Stream with stateful intermediate operation
                startTime = System.currentTimeMillis();
                List<String> parallelStreamResult = randomStrings.parallelStream()
                        .map(String::toUpperCase)
                        .map(String::toLowerCase)
                        .filter(s -> s.length() > 5)
                        .distinct()     // stateful operation
                        .sorted()       // stateful operation
                        .collect(Collectors.toList());
                endTime = System.currentTimeMillis();
                System.out.println("Parallel Stream with stateful ops time: " + (endTime - startTime) + " ms");
            }
        }

        // Function to generate random strings
        private static List<String> generateRandomStrings(int count) {
            List<String> randomStrings = new ArrayList<>();
            Random random = new Random();

            for (int i = 0; i < count; i++) {
                int length = random.nextInt(10) + 1; // Random length between 1 and 10
                String randomString = random.ints(48, 122) // ASCII characters between '0' and 'z'
                        .limit(length)
                        .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                        .toString();
                randomStrings.add(randomString);
            }

            return randomStrings;
        }
    }
