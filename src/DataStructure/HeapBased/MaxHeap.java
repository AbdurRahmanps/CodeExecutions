package DataStructure.HeapBased;

class Max {
    private int[] heap;
    private int size;
    private int capacity;

    public Max(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        heap = new int[capacity];
    }

    private int parent(int i) { return (i - 1) / 2; }
    private int leftChild(int i) { return 2 * i + 1; }
    private int rightChild(int i) { return 2 * i + 2; }

    private void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    // Insert new element
    public void insert(int key) {
        if (size == capacity) {
            System.out.println("Heap is full");
            return;
        }
        heap[size] = key;
        int current = size;
        size++;


        while (current != 0 && heap[parent(current)] < heap[current]) {
            swap(current, parent(current));
            current = parent(current);
        }
    }

    // Remove and return max element
    public int extractMax() {
        if (size == 0) return Integer.MIN_VALUE;
        if (size == 1) {
            size--;
            return heap[0];
        }

        int root = heap[0];
        heap[0] = heap[size - 1];
        size--;
        maxHeapify(0);

        return root;
    }

    // Heapify subtree rooted at i
    private void maxHeapify(int i) {
        int largest = i;
        int left = leftChild(i);
        int right = rightChild(i);

        if (left < size && heap[left] > heap[largest])
            largest = left;
        if (right < size && heap[right] > heap[largest])
            largest = right;

        if (largest != i) {
            swap(i, largest);
            maxHeapify(largest);
        }
    }

    public void printHeap() {
        for (int i = 0; i < size; i++)
            System.out.print(heap[i] + " ");
        System.out.println();
    }
}


public class MaxHeap {
    public static void main(String[] args) {
        Max heap = new Max(10);
        heap.insert(10);
        heap.insert(20);
        heap.insert(5);
        heap.insert(30);

        heap.printHeap(); // 30 20 5 10

        System.out.println("Max: " + heap.extractMax()); // 30
        heap.printHeap(); // 20 10 5
    }
}
