import java.util.ArrayList;
import java.util.NoSuchElementException;

public class heap {

    private final int childrenPerNode;  
    private final ArrayList<Integer> heap;

    //Use of  Constructor
    public heap(int power) {
        if (power < 0) {
            throw new IllegalArgumentException("Power must be non-negative");
        }
        this.childrenPerNode = 1 << power; 
        this.heap = new ArrayList<>();
    }

    // Insert a value into the heap
    public void insert(int value) {
        heap.add(value);
        heapifyUp(heap.size() - 1);
    }

    // Remove and return the maximum value
    public int popMax() {
        if (heap.isEmpty()) {
            throw new NoSuchElementException("Heap is empty");
        }

        int maxValue = heap.get(0);
        int lastValue = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, lastValue);
            heapifyDown(0);
        }

        return maxValue;
    }

    // Restore heap property upwards
    private void heapifyUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / childrenPerNode;

            if (heap.get(index) <= heap.get(parentIndex)) {
                break;
            }

            swap(index, parentIndex);
            index = parentIndex;
        }
    }

    // Restore heap property downwards
    private void heapifyDown(int index) {
        int size = heap.size();

        while (true) {
            int largestIndex = index;

            int firstChildIndex = index * childrenPerNode + 1;

            for (int i = 0; i < childrenPerNode; i++) {
                int childIndex = firstChildIndex + i;

                if (childIndex >= size) {
                    break;
                }

                if (heap.get(childIndex) > heap.get(largestIndex)) {
                    largestIndex = childIndex;
                }
            }

            if (largestIndex == index) {
                break;
            }

            swap(index, largestIndex);
            index = largestIndex;
        }
    }

    // Swap element into heap compare each other heap node 
    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
    // public static void main(String[] args) {
    //     heap heap = new heap(2); 
    //         heap.insert(10);
    //         heap.insert(40);
    //         heap.insert(20);
    //         heap.insert(30);
    //         heap.insert(50);

    //         System.out.println(heap.popMax()); 
    //         System.out.println(heap.popMax()); 
    //         System.out.println(heap.popMax()); 
    //         System.out.println(heap.popMax()); 
    //         System.out.println(heap.popMax()); 
    // }

    
    public static void main(String[] args) {
        heap heap = new heap(3); // 2^3 = 8 children

        heap.insert(15);
        heap.insert(5);
        heap.insert(25);
        heap.insert(35);
        heap.insert(10);

        while (true) {
            try {
                System.out.println(heap.popMax());
            } catch (Exception e) {
                break;
            }
        }
    }



}
