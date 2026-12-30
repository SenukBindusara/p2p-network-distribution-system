import algorithms.DFS;
import graph.NetworkGraph;
import models.Connection;
import models.Peer;

public class DFSTest {
    public static void main(String[] args){
        // Create network
        NetworkGraph network = new NetworkGraph(5);

        //Create peers
        network.addPeer(new Peer(101,"Computer A", 99, true));
        network.addPeer(new Peer(205, "Computer B", 95, true));
        network.addPeer(new Peer(310, "Computer C", 98, true));
        network.addPeer(new Peer(450, "Computer D", 97, true));
        network.addPeer(new Peer(500,"Computer E", 96, true));

        // Create Connection

        // Component 1: A, B, C
        network.addConnection(101, 205,
                new Connection(100, 10, 99, 10));

        network.addConnection(101, 310,
                new Connection(100, 5, 98, 4));

        // Component 2: D, E
        network.addConnection(450, 500,
                new Connection(100, 7, 98, 5));

        //Display network
        network.displayNetwork();

        //Create DFS algorithm
        DFS dfs = new DFS(network);

        //Start DFS from computer A


        //Check network connectivity
        System.out.println("\n====================== CONNECTIVITY TEST ========================");
        boolean connected = dfs.isConnected(310);

        if (connected){
            System.out.println("Network is Connected.");
        }else {
            System.out.println("Network is Disconnected");

        }

        System.out.println("\n========== CONNECTED COMPONENTS ==========");

        int count = dfs.countConnectedComponents();

        System.out.println("Total connected components: " + count);
    }
}
