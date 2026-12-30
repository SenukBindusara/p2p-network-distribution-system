package graph;

import datastructures.LinkedList;
import models.Connection;
import models.Peer;

import java.security.PublicKey;

public class NetworkGraph {

    private Peer [] peers;
    private LinkedList[] adjacencyList;

    private int peerCount;
    private int maxPeers;

    //Constructor
    public NetworkGraph(int maxPeers){
        this.maxPeers = maxPeers;

        peers = new Peer[maxPeers];
        adjacencyList = new LinkedList[maxPeers];

        peerCount = 0;

        for (int i = 0; i < maxPeers; i++){
            adjacencyList[i] = new LinkedList();
        }
    }

    //Find the array index of a peer
    public int findPeerIndex(int peerId){
        for (int i = 0; i < peerCount; i ++){
            if(peers[i].getPeerId() == peerId){
                return i;
            }
        }

        return -1;
    }

    //Add a peer
    public boolean addPeer(Peer peer){
        if(peerCount >= maxPeers){
            System.out.println("Network capacity reached.");
            return false;
        }

        if (findPeerIndex(peer.getPeerId()) != -1){
            System.out.println("Peer already exists. ");
            return false;
        }

        peers[peerCount] = peer;

        peerCount ++;

        System.out.println("Peer add successfully. ");
        return true;
    }

    //Add an undirected connection
    public boolean addConnection(int sourceId, int destinationId, Connection connection){
        int sourceIndex = findPeerIndex(sourceId);
        int destinationIndex = findPeerIndex(destinationId);

        if (sourceIndex == -1 || destinationIndex == -1){
            System.out.println("One or both peers do not exist. ");
            return false;
        }

        if (sourceId == destinationId){
            System.out.println("Self-connection are not allowed.");
            return false;
        }

        if (hasConnection(sourceIndex, destinationId)){
            System.out.println("Connection already exists. ");
            return false;
        }

        adjacencyList[sourceIndex].insert(destinationId, connection);

        //For an undirected network, add reverse connection too
        Connection reverseConnection = new Connection(
                connection.getBandWidth(),
                connection.getLatency(),
                connection.getReliability(),
                connection.getCost()
        );

        adjacencyList[destinationIndex].insert(sourceId,reverseConnection);

        System.out.println("Connection added  successfully.");
        return true;

    }

    //Check whether a direct connection exists
    public boolean hasConnection(int sourceIndex, int destinationId){
        datastructures.Node current = adjacencyList[sourceIndex].getHead();

        while (current != null){
            if (current.getPeerId() == destinationId){
                return true;
            }

            current = current.getNext();
        }

        return false;
    }

    //Display all peers
    public void displayPeers(){
        System.out.println("\n=================== REGISTERED PEERS =====================");

        for (int i = 0 ; i < peerCount; i ++){
            System.out.println(
                    peers[i].getPeerId() + " - " + peers[i].getPeerName()
            );
        }
    }

    // Display the adjacency list
    public void displayNetwork(){
        System.out.println("\n======================= NETWORK GRAPH =====================");
        for (int i = 0; i < peerCount; i++){
            System.out.println(peers[i].getPeerName() + " -> ");
            adjacencyList[i].display();
        }
    }

    //Getters

    public int getPeerCount() {
        return peerCount;
    }

    public Peer getPeer(int index){
        return peers [index];
    }

    public LinkedList getNeighbour(int index){
        return adjacencyList[index];
    }
}
