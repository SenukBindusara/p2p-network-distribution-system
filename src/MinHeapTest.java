import datastructures.MinHeap;
import datastructures.HeapNode;

public class MinHeapTest {

    public static void main(String[] args) {

        MinHeap heap = new MinHeap(5);

        // Insert peers
        heap.insert(101, 15.5);
        heap.insert(205, 8.5);
        heap.insert(310, 20.0);
        heap.insert(450, 3.5);
        heap.insert(500, 12.0);


        System.out.println("Initial Min Heap:");
        heap.displayHeap();

        System.out.println("\nExtracting elements:");

        while (!heap.isEmpty()) {

            HeapNode node = heap.extractMin();

            System.out.println(
                    "Peer ID: " + node.getPeerId()
                            + " | Priority: " + node.getPriority()
            );
        }

        System.out.println("\nHeap testing completed.");
    }
}