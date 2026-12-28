package datastructures;

import models.Connection;

public class LinkedList {

    private Node head;
    private int connectionSize;

    public LinkedList(){
        head = null;
        connectionSize = 0;
    }

    //Insert a new neighbour at the beginning
    public void insert(int peerId, Connection connection){
        Node newNode = new Node(peerId, connection);
        newNode.setNext(head);

        head = newNode;
        connectionSize ++;
    }

    //Display all neighbours
    public void display(){
        Node current = head;
        while (current != null){
            System.out.print(current.getPeerId() + " -> ");
            current = current.getNext();
        }

        System.out.println("NULL");
    }

    //Get the first node
    public Node getHead(){
        return  head;
    }

    //Get list size

    public int getConnectionSize() {
        return connectionSize;
    }

    //Check whether list is empty
    public boolean isEmpty(){
        return head == null;
    }
}
