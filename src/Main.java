import algorithms.Dijkstra;
import datastructures.HeapNode;
import datastructures.LinkedList;
import datastructures.MinHeap;
import graph.NetworkGraph;
import models.Connection;
import models.Peer;

import java.awt.desktop.SystemEventListener;

public class Main {
    public static void main(String[] args){
        System.out.println("=======================================================");
        System.out.println("            P2P NETWORK DISTRIBUTION SYSTEM            ");
        System.out.println("=======================================================");
        System.out.println();
        System.out.println("1. Network Management");
        System.out.println("2. Optimal Delivery Routing");
        System.out.println("3. Constrained Distribution");
        System.out.println("4. Reachability Analysis");
        System.out.println("5. Network Connectivity Analysis");
        System.out.println("6. Performance Evaluation");
        System.out.println("7. Display Network");
        System.out.println("0. Exit");
        System.out.println();
        System.out.println("=======================================================");
        System.out.println("Enter your choice: ");

        System.out.println();
        System.out.println("====================P2P NETWORK TEST===================");

        Peer peer1 = new Peer(1,"computer A",98.5, true);
        System.out.println();
        System.out.println("--------------------PEER DETAILS------------------------");
        peer1.Displaypeer();

        Connection connection1 = new Connection(100,15,99,2.5);
        System.out.println();
        System.out.println("------------------CONNECTION DETAILS--------------------");
        connection1.displayConnection();
        System.out.println();
        System.out.println("====================LINKED LIST TEST===================");

        LinkedList neighbours = new LinkedList();

        Connection c1 = new Connection(100,10,98,2);
        Connection c2 = new Connection(200,15,95,3);
        Connection c3 = new Connection(150,20,99,1);

        neighbours.insert(2,c1);
        neighbours.insert(3,c2);
        neighbours.insert(4,c3);

        System.out.println("\nNeighbouring Peers: ");
        neighbours.display();

        System.out.println("Total Neighbours: " + neighbours.getConnectionSize());

        System.out.println("Is Empty: " + neighbours.isEmpty());

        NetworkGraph network = new NetworkGraph(100);

        network.addPeer(new Peer(1,"computer-A",98,true));
        network.addPeer(new Peer(2,"computer-B",95,true));
        network.addPeer(new Peer(3,"computer-C",99,true));
        network.addPeer(new Peer(4,"computer-D",97,true));
        network.addPeer(new Peer(5,"computer-E",96,true));


        network.addConnection(1,2,new Connection(100,10,98,2));
        network.addConnection(1,3,new Connection(200,15,95,3));
        network.addConnection(2,4,new Connection(150,20,99,1));
        network.addConnection(3,4,new Connection(100,5,97,2));
        network.addConnection(4,5,new Connection(250,10,99,1));

        network.displayPeers();
        network.displayNetwork();

        MinHeap minHeap = new MinHeap(100);

        // Insert elements
        minHeap.insert(1, 20);
        minHeap.insert(2, 10);
        minHeap.insert(3, 30);
        minHeap.insert(4, 5);

        // Display heap
        minHeap.displayHeap();

        // Extract minimum
        HeapNode min = minHeap.extractMin();

        System.out.println("\nExtracted Minimum:");

        System.out.println(
                "Peer ID: " + min.getPeerId()
                        + " | Priority: " + min.getPriority()
        );

        // Display after extraction
        minHeap.displayHeap();



        // Add connections with costs
        network.addConnection(1, 2,
                new Connection(100, 10, 98, 10));

        network.addConnection(1, 3,
                new Connection(200, 15, 95, 15));

        network.addConnection(2, 3,
                new Connection(150, 12, 99, 12));

        network.addConnection(2, 4,
                new Connection(150, 20, 99, 8));

        network.addConnection(3, 4,
                new Connection(100, 5, 97, 5));

        network.addConnection(4, 5,
                new Connection(250, 10, 99, 20));

        // Display network
        network.displayNetwork();

        // Create Dijkstra algorithm
        Dijkstra dijkstra = new Dijkstra(network);

        // Find shortest paths from Computer-A
        dijkstra.findShortestPath(1);

        // Display shortest paths
        dijkstra.displayShortestPath(2);
        dijkstra.displayShortestPath(3);
        dijkstra.displayShortestPath(4);
        dijkstra.displayShortestPath(5);

    }

}
