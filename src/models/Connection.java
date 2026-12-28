package models;

public class Connection {
    private double bandWidth;
    private double latency;
    private double reliability;
    private double cost;

    public Connection(double bandWidth, double latency, double reliability, double cost){
        this.bandWidth = bandWidth;
        this.latency = latency;
        this.reliability = reliability;
        this.cost = cost;
    }

    public double getBandWidth(){
        return bandWidth;
    }

    public double getLatency(){
        return latency;
    }

    public double getReliability() {
        return reliability;
    }

    public double getCost() {
        return cost;
    }


    public void displayConnection(){
        System.out.println("Bandwidth: " + bandWidth + " Mbps");
        System.out.println("Latency: " + latency + " ms");
        System.out.println("Reliability "+ reliability + "%");
        System.out.println("Cost "+ cost);
    }
}
