class heap {
    private int[] arr;
    private int maxSize;
    private int heapSize;

    // Constructor
    public heap(int maxSize) {
        this.maxSize = maxSize;
        this.heapSize = 0;
        this.arr = new int[maxSize];
    }

    public int parent(int i) {
        return (i - 1) / 2;
    }

    public int child(int j) {
        return 2 * j + 1;
    }

    private int lChild(int i) {
        return 2 * i + 1;
    }


    private int rChild(int i) {
        return 2 * i + 2;
    }

    public int getMax() {
        return arr[0];
    }

    public int curSize() {
        return heapSize;
    }
}
public class Main {
    public static void main(String[] args) {

    }
}