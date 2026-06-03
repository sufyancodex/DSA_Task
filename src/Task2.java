// Java code to implement a Max Heap
public class Task2 {
    private int[] arr;
    private int maxSize;
    private int heapSize;

    // Constructor
    public Task2(int maxSize) {
        this.maxSize = maxSize;
        this.heapSize = 0;
        this.arr = new int[maxSize];
    }

    // Get index of parent
    private int parent(int i) {
        return (i - 1) / 2;
    }

    // Get index of left child
    private int lChild(int i) {
        return 2 * i + 1;
    }

    // Get index of right child
    private int rChild(int i) {
        return 2 * i + 2;
    }

    // Get maximum (root) element
    public int getMax() {
        return arr[0];
    }

    // Get current heap size
    public int curSize() {
        return heapSize;
    }

    // Swap helper
    private void swap(int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Insert key
    public void insertKey(int x) {
        if (heapSize == maxSize) {
            System.out.println("\nOverflow: Could not insertKey\n");
            return;
        }

        int i = heapSize;
        arr[i] = x;
        heapSize++;

        while (i != 0 && arr[parent(i)] < arr[i]) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    // Increase key at index i to newVal
    public void increaseKey(int i, int newVal) {
        arr[i] = newVal;
        while (i != 0 && arr[parent(i)] < arr[i]) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    // Remove max element (root)
    public int removeMax() {
        if (heapSize <= 0)
            return Integer.MIN_VALUE;
        if (heapSize == 1) {
            heapSize--;
            return arr[0];
        }

        int root = arr[0];
        arr[0] = arr[heapSize - 1];
        heapSize--;
        maxHeapify(0);

        return root;
    }

    // Delete key at index i
    public void deleteKey(int i) {
        increaseKey(i, Integer.MAX_VALUE);
        removeMax();
    }

    // Heapify at index i
    private void maxHeapify(int i) {
        int l = lChild(i);
        int r = rChild(i);
        int largest = i;

        if (l < heapSize && arr[l] > arr[largest])
            largest = l;
        if (r < heapSize && arr[r] > arr[largest])
            largest = r;

        if (largest != i) {
            swap(i, largest);
            maxHeapify(largest);
        }
    }

    // Main method to test
    public static void main(String[] args) {
        MaxHeap h = new MaxHeap(15);
        System.out.println("Entered 6 keys:- 3, 10, 12, 8, 2, 14");

        h.insertKey(3);
        h.insertKey(10);
        h.insertKey(12);
        h.insertKey(8);
        h.insertKey(2);
        h.insertKey(14);

        System.out.println("The current size of the heap is " + h.curSize());
        System.out.println("The current maximum element is " + h.getMax());

        h.deleteKey(2);
        System.out.println("The current size of the heap is " + h.curSize());

        h.insertKey(15);
        h.insertKey(5);
        System.out.println("The current size of the heap is " + h.curSize());
        System.out.println("The current maximum element is " + h.getMax());
    }
}
