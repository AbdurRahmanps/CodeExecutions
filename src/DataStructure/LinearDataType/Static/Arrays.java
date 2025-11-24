package DataStructure.LinearDataType.Static;

public class Arrays {
    public static void main(String[] args) {
        int[] array = new int[11];

        for(int i=0;i< array.length;i++){
            array[i] = i+1;
        }
        System.out.println("Array Content: ");
        display(array);
        System.out.println();

        System.out.println("After placed in the middle element: ");
        insertAtMiddle(array,100);
        display(array);
        System.out.println();

        System.out.println("After deleted  the  element according to index: ");
        deleteAtIndex(array,5);
        display(array);
        System.out.println();

    }


    static public void insertAtMiddle(int[] array, int value) {
        int mid = array.length/2;
        for (int i = array.length - 1; i > mid; i--) {
            array[i] = array[i - 1];   // shift right
        }
        array[mid] = value;
    }

    static public void deleteAtIndex(int[] array, int index){
        for(int i = index; i < array.length-1; i++){
            array[i] = array[i+1];
        }
        array[array.length-1] = 0;
    }

    static public void display(int[] array){
        for (int j : array) {
            System.out.print(j + " ");
        }
    }
}
