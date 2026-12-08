package flattestroute;

public class Edge {
    private final int destination;
    private final double elevationGain;
    private final double slope;

    public Edge(int destination, double elevationGain, double slope) {
        this.destination = destination;
        this.elevationGain = elevationGain;
        this.slope = slope;
    }

    public int getDestination() {
        return destination;
    }

    public double getElevationGain() {
        return elevationGain;
    }

    public double getSlope() {
        return slope;
    }
}
