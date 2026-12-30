package algorithms;

import com.sun.source.tree.WhileLoopTree;
import datastructures.HeapNode;
import datastructures.LinkedList;
import datastructures.MinHeap;
import datastructures.Node;
import graph.NetworkGraph;
import models.Connection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Dijkstra {

    private NetworkGraph network;
    private double[] distances;
    private int[] previous;
    private boolean[] visited;

    //Constructor
    public Dijkstra(NetworkGraph network){
        this.network = network;
    }

    public void initialize(int sourceIndex){
        int numberOfPeers = network.getPeerCount();

        distances = new double[numberOfPeers];
        previous = new int[numberOfPeers];
        visited = new boolean[numberOfPeers];

        //Initialize all distances to infinity
        for (int i = 0; i < numberOfPeers; i ++){
            distances[i] = Double.POSITIVE_INFINITY;
            previous[i] = -1;
            visited[i] = false;
        }

        //Starting peer has distance zero
        distances[sourceIndex] = 0;
    }

    public void findShortestPath(int sourcePeerId){

        // Convert peer ID into array index
        int sourceIndex = network.findPeerIndex(sourcePeerId);

        if (sourceIndex == -1 ){
            System.out.println("Source peer dose not exist.");
            return;
        }

        //Initialize arrays
        initialize(sourceIndex);

        //Create our custom Min Heap
        MinHeap minHeap = new MinHeap(network.getPeerCount() * 10 + 1);

        //Insert starting peer
        minHeap.insert(sourcePeerId, 0);

        //Process peers while heap is not empty
        while (!minHeap.isEmpty()){
            //Extract peer with the smallest distance
            HeapNode currentNode = minHeap.extractMin();
            int currentPeerId = currentNode.getPeerId();
            int currentIndex = network.findPeerIndex(currentPeerId);

            //Skip outdated or already process
            if(visited[currentIndex]){
                continue;
            }

            if (currentNode.getPriority() > distances[currentIndex]){
                continue;
            }

            visited[currentIndex] = true;

            //Get neighbours
            LinkedList neighbours = network.getNeighbour(currentIndex);
            Node neighbour = neighbours.getHead();

            //Visit every neighbour
            while (neighbour != null){
                int neighbourId = neighbour.getPeerId();
                int neighbourIndex = network.findPeerIndex(neighbourId);
                Connection connection = neighbour.getConnection();
                double edgeCost = connection.getCost();

                // Calculate alternative distance
                double newDistance = distances[currentIndex] + edgeCost;

                // Relaxation
                if (!visited[neighbourIndex] && newDistance < distances[neighbourIndex]){
                    distances[neighbourIndex] = newDistance;
                    previous[neighbourIndex] = currentIndex;
                    minHeap.insert(neighbourId, newDistance);
                }

                neighbour = neighbour.getNext();
            }
        }
    }

    public List<Integer> getShortestPath(int destinationPeerId){
        int destinationIndex = network.findPeerIndex(destinationPeerId);

        if (destinationIndex == -1){
            return Collections.emptyList();
        }

        //Check whether destination is reachable.
        if (distances[destinationIndex] == Double.POSITIVE_INFINITY){
            return Collections.emptyList();
        }
        List<Integer>path = new ArrayList<>();

        int currentIndex = destinationIndex;

        //Track backward using previous array
        while (currentIndex != -1){
            path.add(network.getPeer(currentIndex).getPeerId());
            currentIndex = previous[currentIndex];
        }

        //Reverse to get source-to-destination order
        Collections.reverse(path);
        return path;
    }

    public double getDistance(int destinationPeerId){
        int destinationIndex = network.findPeerIndex(destinationPeerId);

        if (destinationIndex == -1){
            return Double.POSITIVE_INFINITY;
        }

        return distances[destinationIndex];
    }

    public void displayShortestPath(int destinationPeerId){
        int destinationIndex = network.findPeerIndex(destinationPeerId);

        if (destinationIndex == -1 ){
            System.out.println("Destination peer does not exist.");
            return;
        }

        if (distances == null){
            System.out.println("Run Dijkstra first.");
            return;
        }

        if (distances[destinationIndex] == Double.POSITIVE_INFINITY){
            System.out.println("No route available.");
            return;
        }

        List<Integer>path = getShortestPath(destinationPeerId);

        System.out.println("\n==================SHORTEST PATH==================");
        for (int i = 0; i < path.size(); i ++){
            int peerId = path.get(i);
            int peerIndex = network.findPeerIndex(peerId);

            System.out.println(network.getPeer(peerIndex).getPeerName());

            if (i < path.size() - 1){
                System.out.print(" -> ");
            }
        }
        System.out.println();
        System.out.println("Total Cost: " + distances[destinationIndex]);
    }

    public void shortestPath(int sourceIndex){

        int numberOfPeers = network.getPeerCount();
        //Initialize arrays
        initialize(sourceIndex);

        //Create Min heap
        MinHeap minHeap = new MinHeap(numberOfPeers);

        //Insert starting peer
        minHeap.insert(sourceIndex,0);
        //Process peers
        while (!minHeap.isEmpty()){
            HeapNode current = minHeap.extractMin();
            int currentIndex = current.getPeerId();

            //skip already visited peers.
            if (visited[currentIndex]){
                continue;
            }

            visited[currentIndex] = true;

            LinkedList neighbours = network.getNeighbour(currentIndex);
            Node currents = neighbours.getHead();
            while (currents != null){
                //Get neighbouring peer ID
                int neigbouringId = currents.getPeerId();
                int neighbouringIndex = network.findPeerIndex(neigbouringId);
                currents = currents.getNext();
            }
        }
    }
}
