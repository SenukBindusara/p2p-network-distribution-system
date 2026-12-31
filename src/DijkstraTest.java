import algorithms.ArticulationPoint;
import graph.NetworkGraph;
import models.Peer;
import models.Connection;
import algorithms.Dijkstra;

public class DijkstraTest {

    public static void main(String[] args) {

        // Create network
        NetworkGraph network = new NetworkGraph(5);

        // Create peers
        network.addPeer(new Peer(101, "Computer A", 99, true));
        network.addPeer(new Peer(205, "Computer B", 95, true));
        network.addPeer(new Peer(310, "Computer C", 98, true));
        network.addPeer(new Peer(450, "Computer D", 97, true));
        network.addPeer(new Peer(500, "Computer E", 96, true));

        // Create connections

        network.addConnection(101, 205,
                new Connection(100, 10, 99, 10));

        network.addConnection(101, 310,
                new Connection(100, 5, 98, 4));

        network.addConnection(310, 205,
                new Connection(100, 8, 97, 3));

        network.addConnection(205, 450,
                new Connection(100, 6, 99, 2));

        network.addConnection(310, 450,
                new Connection(100, 12, 96, 8));

        network.addConnection(450, 500,
                new Connection(100, 7, 98, 5));

        // Display network
        network.displayNetwork();

        // Create Dijkstra algorithm
        Dijkstra dijkstra = new Dijkstra(network);

        // Calculate shortest paths from Computer A
        dijkstra.findShortestPath(101);

        // Display shortest paths
        System.out.println("\n========== DIJKSTRA RESULTS ==========");

        dijkstra.displayShortestPath(101);
        dijkstra.displayShortestPath(205);
        dijkstra.displayShortestPath(310);
        dijkstra.displayShortestPath(450);
        dijkstra.displayShortestPath(500);


        ArticulationPoint ap = new ArticulationPoint(network);
        ap.findArticulationPoint();
        ap.displayArticulationPoint();
    }
}