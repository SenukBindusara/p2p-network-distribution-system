package algorithms;

import datastructures.LinkedList;
import datastructures.Node;
import graph.NetworkGraph;

public class DFS {
    private NetworkGraph network;
    private boolean[] visited;

    //Constructor
    public DFS(NetworkGraph network){
        this.network = network;
        this.visited = new boolean[network.getPeerCount()];
    }

    //Deep First Search
    public void dfs(int peerId){
        int startIndex = network.findPeerIndex(peerId);

        if(startIndex == -1){
            System.out.println("Peer dose not exist.");
            return;
        }

        //Reset visited array
        visited = new boolean[network.getPeerCount()];
        System.out.println("===================DFS TRAVERSAL=====================");
        dfsRecursive(startIndex);
    }

    //Recursive DFS
    private void dfsRecursive(int currentIndex){
        //Marks current peer as visited
        visited[currentIndex] = true;

        //Display current peer
        System.out.print(network.getPeer(currentIndex).getPeerName() + " -> ");


        //Get neighbours
        LinkedList neighbours = network.getNeighbour(currentIndex);
        Node current = neighbours.getHead();

        while (current != null) {
            int neighbourIndex = network.findPeerIndex(current.getPeerId());

            //Visited only unvisited neighbours
            if (neighbourIndex != -1 && !visited[neighbourIndex]){
                dfsRecursive(neighbourIndex);
            }

            current = current.getNext();
        }
        System.out.println();
    }

    public boolean isConnected(int peerId){
        int startIndex = network.findPeerIndex(peerId);

        if (startIndex == -1){
            System.out.println("Peer dose not exist.");
            return false;
        }

        // Reset visited array
        visited = new boolean[network.getPeerCount()];

        //Perform DFS
        dfsRecursive(startIndex);

        //Check whether every peer was visited
        for (int i = 0; i < visited.length; i ++){
            if (!visited[i]){
                return false;
            }
        }

        return true;
    }

    public int countConnectedComponents(){
        //Reset visited array
        visited = new boolean[network.getPeerCount()];

        int componentCount = 0;

        //Check every peer
        for (int i = 0; i < network.getPeerCount(); i ++){
            //If peer is not visited, a new component exists
            if (!visited[i]){
                componentCount ++;
                //Explore this connected component
                dfsRecursive(i);
                System.out.println();
            }
        }
        return componentCount;
    }
}
