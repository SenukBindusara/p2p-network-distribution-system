package datastructures;

public class HeapNode {

    private int peerId;
    private double priority;

    public HeapNode(int peerId, double priority){
        this.peerId = peerId;
        this.priority = priority;
    }

    public int getPeerId(){
        return peerId;
    }

    public double getPriority() {
        return priority;
    }

    public void setPriority(int priority){
        this.priority = priority;
    }
}
