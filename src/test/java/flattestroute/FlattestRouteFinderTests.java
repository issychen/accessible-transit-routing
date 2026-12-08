package flattestroute;

import net.jqwik.api.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class FlattestRouteFinderTests {

    @Example
    void basicPathWithLowestElevation() {
        Map<Integer, List<Edge>> graph = new HashMap<>();
        graph.put(1, List.of(new Edge(2, 5.0, 0.1), new Edge(3, 10.0, 0.2)));
        graph.put(2, List.of(new Edge(3, 2.0, 0.1)));
        graph.put(3, List.of());

        SimpleFlattestRouteFinder routeFinder = new SimpleFlattestRouteFinder(graph);
        List<Integer> route = routeFinder.findRoute(1, 3);

        assertEquals(Arrays.asList(1, 2, 3), route);
    }

    @Example
    void slopeFilteringRemovesSteepEdges() {
        Map<Integer, List<Edge>> graph = new HashMap<>();
        graph.put(1, List.of(new Edge(2, 5.0, 0.5), new Edge(3, 10.0, 0.8)));
        graph.put(2, List.of(new Edge(3, 2.0, 0.4)));
        graph.put(3, List.of());

        SimpleFlattestRouteFinder routeFinder = new SimpleFlattestRouteFinder(graph);
        routeFinder.setMaxSlope(0.5); // Only edges with slope <= 0.5 are allowed
        List<Integer> route = routeFinder.findRoute(1, 3);

        assertEquals(Arrays.asList(1, 2, 3), route);
    }

    @Example
    void startEqualsEnd() {
        Map<Integer, List<Edge>> graph = new HashMap<>();
        graph.put(1, List.of(new Edge(2, 5.0, 0.1)));
        graph.put(2, List.of());

        SimpleFlattestRouteFinder routeFinder = new SimpleFlattestRouteFinder(graph);
        List<Integer> route = routeFinder.findRoute(1, 1);

        assertEquals(Arrays.asList(1), route);
    }

    @Example
    void unreachableNodeReturnsEmptyList() {
        Map<Integer, List<Edge>> graph = new HashMap<>();
        graph.put(1, List.of(new Edge(2, 5.0, 0.1)));
        graph.put(2, List.of());
        graph.put(3, List.of()); // Node 3 is disconnected

        SimpleFlattestRouteFinder routeFinder = new SimpleFlattestRouteFinder(graph);
        List<Integer> route = routeFinder.findRoute(1, 3);

        assertTrue(route.isEmpty());
    }

    @Example
    void invalidSlopeThrowsIllegalArgumentException() {
        Map<Integer, List<Edge>> graph = new HashMap<>();
        graph.put(1, List.of(new Edge(2, 5.0, 0.1)));
        graph.put(2, List.of());

        SimpleFlattestRouteFinder routeFinder = new SimpleFlattestRouteFinder(graph);

        assertThrows(IllegalArgumentException.class, 
            () -> routeFinder.setMaxSlope(-1.0));
    }
}
