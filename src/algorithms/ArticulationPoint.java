package algorithms;

import datastructures.LinkedList;
import datastructures.Node;
import graph.NetworkGraph;

public class ArticulationPoint {

    private NetworkGraph network;
    private boolean[] visited;
    private int[] discovery;
    private int[] low;
    private int[] parent;
    private boolean[] articulationPoint;

    private int time;

    public ArticulationPoint(NetworkGraph network){
        this.network = network;

        int size = network.getPeerCount();
        visited = new boolean[size];
        discovery = new int[size];
        low = new int[size];
        parent = new int[size];
        articulationPoint = new boolean[size];

        time = 0;

        for (int i = 0; i < size; i ++){
            parent[i] = -1;
        }
    }

    public void findArticulationPoint(){
        int size = network.getPeerCount();

        for (int i = 0; i<size; i++){
            if (!visited[i]){
                dfs(i);
            }
        }
    }

    public void dfs(int current){
        visited[current] = true;
        discovery[current] = ++time;
        low[current] = discovery[current];
        int childCount = 0;

        LinkedList neighbours = network.getNeighbour(current);
        Node node = neighbours.getHead();

        while (node != null){
            int neighbourId = node.getPeerId();
            int neighbourIndex = network.findPeerIndex(neighbourId);

            //We will implement the DFS logic here.
            if (!visited[neighbourIndex]){
                childCount++;
                parent[neighbourIndex] = current;
                dfs(neighbourIndex);
                low[current] = Math.min(low[current], low[neighbourIndex]);
                if (parent[current] != -1 && low[neighbourIndex] >= discovery[current]){
                    articulationPoint[current] = true;
                }

            } else if (neighbourIndex != parent[current]) {
               low[current] = Math.min(low[current], discovery[neighbourIndex]);
            }
            node = node.getNext();
        }

        if (parent[current] == -1 && childCount > 1 ){
            articulationPoint[current] = true;
        }
    }

    public void displayArticulationPoint(){
        System.out.println("\n==================== CRITICAL PEERS ====================");
        boolean found = false;

        for (int i = 0; i < network.getPeerCount(); i ++){
            if (articulationPoint[i]){
                System.out.println("Peer ID: " + network.getPeer(i).getPeerId());
                System.out.println("Peer Name: " + network.getPeer(i).getPeerName());
                found = true;
            }
        }

        if (!found){
            System.out.println("No articulation point found.");
        }
    }
}
