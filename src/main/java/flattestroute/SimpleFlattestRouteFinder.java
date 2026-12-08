package flattestroute;

import java.util.*;

public class SimpleFlattestRouteFinder implements FlattestRouteFinder {

    private final Map<Integer, List<Edge>> graph;
    private double maxSlope;

    public SimpleFlattestRouteFinder(Map<Integer, List<Edge>> graph) {
        this.graph = graph;
        this.maxSlope = Double.MAX_VALUE; // Default to no slope constraint
    }

    @Override
    public void setMaxSlope(double maxSlope) {
        if (maxSlope < 0) {
            throw new IllegalArgumentException("Slope must be non-negative");
        }
        this.maxSlope = maxSlope;
    }

    @Override
    public List<Integer> findRoute(int startNodeId, int endNodeId) {
        if (startNodeId == endNodeId) {
            List<Integer> single = new ArrayList<>();
            single.add(startNodeId);
            return single;
        }
        // Distance map to store the shortest distance to each node
        Map<Integer, Double> distances = new HashMap<>();
        // Predecessor map to reconstruct the path
        Map<Integer, Integer> predecessors = new HashMap<>();
        // Priority queue to process nodes by shortest distance
        PriorityQueue<NodeDistance> pq = new PriorityQueue<>(Comparator.comparingDouble(nd -> nd.distance));

        // Initialize distances
        for (Integer node : graph.keySet()) {
            distances.put(node, Double.POSITIVE_INFINITY);
            for (Edge e : graph.get(node)) {
                distances.putIfAbsent(e.getDestination(), Double.POSITIVE_INFINITY);
            }
        }
        
        distances.put(startNodeId, 0.0);
        pq.add(new NodeDistance(startNodeId, 0.0));

        // Dijkstra's algorithm
        while (!pq.isEmpty()) {
            NodeDistance current = pq.poll();
            int currentNode = current.getNodeId();

            // If we reach the end node, stop
            if (currentNode == endNodeId) {
                break;
            }

            // Process neighbors
            for (Edge edge : graph.getOrDefault(currentNode, Collections.emptyList())) {
                if (edge.getSlope() > maxSlope) {
                    continue;
                }
                
                int neighbor = edge.getDestination();
                double newDistance = distances.get(currentNode) + edge.getElevationGain();
                
                if (newDistance < distances.get(neighbor)) {
                    distances.put(neighbor, newDistance);
                    predecessors.put(neighbor, currentNode);
                    pq.add(new NodeDistance(neighbor, newDistance));
                }

                
            }
        }

        // Reconstruct the path
        List<Integer> path = new ArrayList<>();

        if (!predecessors.containsKey(endNodeId) && startNodeId != endNodeId) {
            return new ArrayList<>();
        }

        Integer currentNode = endNodeId;

        while (currentNode != null) {
            path.add(0, currentNode);
            currentNode = predecessors.get(currentNode);
        }

        if (path.size() > 0 && path.get(0) == startNodeId) {
            return path;
        }

        return new ArrayList<>();
    }

    @Override
    public void reset() {
        // Reset the max slope to default
        this.maxSlope = Double.MAX_VALUE;
    }

   

   
}
