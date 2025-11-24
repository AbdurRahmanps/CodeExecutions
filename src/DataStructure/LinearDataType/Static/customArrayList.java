package DataStructure.LinearDataType.Static;

class ArrayList<T>{
    int capacity = 10;
    Object[] array=new Object[capacity];
    int elementIndex = 0;

    public void add(T element){
        if(elementIndex == capacity){
            array = restoreSize(array,capacity);
        }
        array[elementIndex++] = element;
    }

    public void add(int index,T element){
        for(int i = array.length-1;i>index;i--){
            array[i]=array[i-1];
        }
        array[index]=element;
    }

    public T get(int index){
        return (T)array[index];
    }

    public void remove(int index){
        for(int i = index; i < array.length-1; i++){
            array[i] = array[i+1];
        }
        array[array.length-1] = 0;
        elementIndex--;
    }

    public void set(int index, T element){
        array[index] = element;
    }

    public boolean contains(Object element){
        for(int i = 0; i < array.length; i++){
            if(element.equals(array[i])) {
                return true;
            }
        }
        return false;
    }

    public int indexOf(Object element){
        for(int i = 0; i < array.length; i++){
            if(element.equals(array[i])) {
                return i;
            }
        }
        return -1;
    }

    public int size(){
        return elementIndex;
    }

    public boolean isEmpty() {
        return elementIndex == 0;
    }

    public Object[] restoreSize(Object[] array,int capacity){
        Object[] newArray = new Object[2 * array.length];
        for(int i = 0; i < array.length; i++){
            newArray[i] = array[i];
        }
        return newArray;
    }
}

public class customArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        System.out.println("Adding Array Elements: ");
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60);

        System.out.println();
        System.out.println("To get the arrays: ");
        for (int i=0;i<list.size();i++){
            System.out.print(list.get(i)+" ");
        }

        System.out.println("\n");
        System.out.println("Removing Array Elements: ");
        list.remove(0);
        list.remove(1);
        for (int i=0;i<list.size();i++){
            System.out.print(list.get(i)+" ");
        }

        System.out.println("\n");
        System.out.println("For setting the elements in an array by index");
        list.set(0,100);
        list.set(0,200);
        for (int i=0;i<list.size();i++){
            System.out.print(list.get(i)+" ");
        }


        System.out.println("\n");
        System.out.println("To check if the elements present in the array: ");
        if(list.contains(200)){
            System.out.println("The element is present in the array");
        } else {
            System.out.println("The element is not present in the array");
        }


        System.out.println("\n");
        System.out.println("To get the element index: ");
        System.out.println("The element index: "+list.indexOf(200));


        System.out.println("\n");
        System.out.println("To get the size: ");
        System.out.println("The size of the list: "+list.size());


        System.out.println("\n");
        System.out.println("Is element present in the array ");
        System.out.println("The list empty is: "+list.isEmpty());






    }

}
