package Generics;

// Generic Class

class Box<T>{
    T object;
    public Box(T object){
        this.object = object;
    }
    public T getObject() {
        return object;
    }
}
public class Main {
    public static void main(String[] args) {
        Box<Integer> integerBox = new Box<Integer>(10);
        Box<String> stringBox = new Box<String>("Hello");
        System.out.println(integerBox.getObject().getClass().getName()+" box ");
        System.out.println(stringBox.getObject().getClass().getName()+ " BOX");
    }
}


