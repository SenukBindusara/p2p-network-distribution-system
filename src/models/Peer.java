package models;

import java.lang.classfile.attribute.PermittedSubclassesAttribute;

public class Peer {
    private int peerId;
    private String peerName;
    private double reliability;
    private boolean canRelay;

    public Peer(int peerId, String peerName, double reliability, boolean canRelay){
        this.peerId = peerId;
        this.peerName = peerName;
        this.reliability = reliability;
        this.canRelay = canRelay;
    }

    public int getPeerId(){
        return peerId;
    }

    public String getPeerName(){
        return peerName;
    }

    public double getReliability(){
        return reliability;
    }

    public boolean canRelay(){
        return canRelay;
    }

    public void Displaypeer(){
        System.out.println("Peer ID: "+ peerId);
        System.out.println("Peer Name: " + peerName);
        System.out.println("Reliability: " + reliability);
        System.out.println("Can Relay: " + canRelay);
    }
}
