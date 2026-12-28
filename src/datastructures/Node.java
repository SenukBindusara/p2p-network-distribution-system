package datastructures;

import models.Connection;

public class Node {

    private int peerId;
    private Connection connection;
    private Node next;

    public Node(int peerId, Connection connection){
        this.peerId = peerId;
        this.connection = connection;
        this.next = null;
    }

    public int getPeerId(){
        return peerId;
    }

    public Connection getConnection() {
        return connection;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node next){
        this.next = next;
    }
}
