import algorithms.ArticulationPoint;
import graph.NetworkGraph;
import models.Connection;
import models.Peer;

public class TestTarjansAlgorithm {
    public static void main(String[] args){
        NetworkGraph network = new NetworkGraph(5);

        network.addPeer(new Peer(101,"Computer A", 99, true));
        network.addPeer(new Peer(205, "Computer B", 95, true));
        network.addPeer(new Peer(310, "Computer C", 98, true));
        network.addPeer(new Peer(450, "Computer D", 97, true));
        network.addPeer(new Peer(500,"Computer E", 96, true));


        network.addConnection(101,205,
                new Connection(100, 10, 99, 10));

        network.addConnection(205,310,
                new Connection(100, 5, 98, 4));

        network.addConnection(310,101,
                new Connection(100, 7, 98, 5));

        //network.addConnection(310,500,
                //new Connection(100, 10, 99, 10));


        ArticulationPoint ap = new ArticulationPoint(network);

        ap.findArticulationPoint();
        ap.displayArticulationPoint();
    }

}
