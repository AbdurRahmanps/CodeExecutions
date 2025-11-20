package Lambdas;

import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;

class Util {
    public static final Function<String, Integer> lengthFunc = s -> s.length();
}
public class Basic {
    public static void main(String[] args) {
        HashMap<String, Integer> studentDetails = new HashMap<>();
        studentDetails.put("Abdur" ,98);
        studentDetails.put("Ragav" ,100);
        studentDetails.put("Shahid" ,78);
        studentDetails.put("Yashwanth" ,88);



        studentDetails.forEach((s,x) -> System.out.println("Student details : " + s +" --> "+ "Roll No "+x));
        System.out.println("-----------------------------------------------------------------------");

        BiFunction<String,Integer,Boolean> isStudent = (name, mark) -> mark > 85;

        studentDetails.forEach((name,mark) -> {
            if(isStudent.apply(name,mark)){
                System.out.println("Student details : " + name + " --> " + mark);
            }
    });

        System.out.println(Util.lengthFunc.apply("Hello People"));
    }
}
