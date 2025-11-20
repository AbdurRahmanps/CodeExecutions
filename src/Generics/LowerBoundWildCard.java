package Generics;


import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

class LoweBoundExample {
    public void addNumbers(List<? super Integer> list) {
        list.add(1);
        list.add(2);

        // can read and Stored in object class alone
    }
}

public class LowerBoundWildCard {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        LoweBoundExample loweBoundExample = new LoweBoundExample();
        loweBoundExample.addNumbers(list);
    }
}
