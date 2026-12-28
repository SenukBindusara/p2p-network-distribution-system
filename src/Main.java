import datastructures.LinkedList;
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



    }

}
