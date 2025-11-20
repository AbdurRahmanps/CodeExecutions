package Generics;


class  Printer{

    <T> void print(T obj){
        System.out.println(obj);
    }
}

public class GenericMethod {
    public static void main(String[] args) {
        Printer printer = new Printer();
        printer.print("Hello");
        printer.<Integer>print(10);
    }
}
