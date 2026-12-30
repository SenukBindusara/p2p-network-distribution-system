package datastructures;

import static java.util.Collections.swap;

public class MinHeap {

    private HeapNode[] heap;
    private int size;
    private int capacity;

    // Constructor
    public MinHeap(int capacity){
        this.capacity = capacity;
        heap = new HeapNode[capacity];
        size = 0;
    }


    public void  insert(int peerId, double priority){
        if (size == capacity){
            System.out.println("Heap is full.");
            return;
        }

        HeapNode newNode = new HeapNode(peerId, priority);
        heap[size] = newNode;
        int currentIndex = size;
        size ++;

        heapifyUp(currentIndex);

    }

    public void heapifyUp (int index){
        while (index > 0 ){
            int paraentIndex= (index - 1) / 2;
            if (heap[index].getPriority() < heap[paraentIndex].getPriority()){
                swap(index, paraentIndex);
                index = paraentIndex;
            }else {
                break;
            }
        }
    }

    private void swap(int firstIndex, int secondIndex) {
        HeapNode temp = heap[firstIndex];
        heap[firstIndex] = heap[secondIndex];
        heap[secondIndex] = temp;
    }

    public HeapNode extractMin (){
        if (size == 0){
            System.out.println("Heap is empty.");
            return null;
        }

        //Store the smallest element
        HeapNode minNode = heap[0];

        //Move the last element to the root
        heap[0] = heap[size - 1];

        //Remove the last element
        heap[size - 1] = null;

        size --;

        //Restore Min Heap property
        if(size > 0){
            heapifyDown(0);
        }

        return minNode;
    }

    public void heapifyDown (int index){
        while (true){
            int smallest = index;

            int leftChild = (2 * index) + 1;

            int rightChild = (2 * index) + 2;

            //Check left child
            if (leftChild < size && heap[leftChild].getPriority() < heap[smallest].getPriority()){
                smallest = leftChild;
            }

            //Check the right child
            if (rightChild < size && heap[rightChild].getPriority() < heap[smallest].getPriority()){
                smallest = rightChild;
            }

            //Parent is already smaller
            if (smallest == index){
                break;
            }

            //Swap parent and smallest child
            swap(index, smallest);
            index = smallest;
        }
    }

    public void  displayHeap(){
        System.out.println("\nMin Heap");

        for (int i = 0; i < size; i ++){
            System.out.println(
                    "Peer ID : " + heap[i].getPeerId() + " | Priority : "+ heap[i].getPriority()
            );
        }
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public HeapNode getMin(){
        if (isEmpty()){
            return null;
        }

        return heap[0];
    }

    public int getSize(){
        return size;
    }

}
