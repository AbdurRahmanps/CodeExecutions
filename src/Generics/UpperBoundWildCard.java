package Generics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class UpperBoundExample {
    public void print(List<? extends Number> list) {
        for (Number number : list) {
            System.out.print(number+" ");
        }
        System.out.println();

        // Can only be read cannot be written and if want to write means only null value can be added
    }
}

public class UpperBoundWildCard {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
        List<Double> list2 = Arrays.asList(1.3, 2.3, 33.3, 4.3, 5.3);

        UpperBoundExample upperBoundExample = new UpperBoundExample();
        upperBoundExample.print(list);
        upperBoundExample.print(list2);
    }
}
