package flattestroute;

public class NodeDistance implements Comparable<NodeDistance> {
    private final int nodeId;
    public final double distance;

    public NodeDistance(int nodeId, double distance) {
        this.nodeId = nodeId;
        this.distance = distance;
    }

    public int getNodeId() {
        return nodeId;
    }

    public double getDistance() {
        return distance;
    }

    @Override
    public int compareTo(NodeDistance other) {
        return Double.compare(this.distance, other.distance);
    }

    
}
    

