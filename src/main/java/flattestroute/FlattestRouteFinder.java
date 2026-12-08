package flattestroute;

import java.util.List;

public interface FlattestRouteFinder {

    /**
     * Sets the maximum slope constraint for the route.
     * 
     * @param maxSlope the maximum slope allowed
     */
    void setMaxSlope(double maxSlope);

    /**
     * Finds the flattest route from the start node to the end node.
     * 
     * @param startNodeId the ID of the start node
     * @param endNodeId the ID of the end node
     * @return a list of node IDs representing the route, or an empty list if no route is found
     */
    List<Integer> findRoute(int startNodeId, int endNodeId);

    /**
     * Resets the internal state of the route finder.
     */
    void reset();
}
