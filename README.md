# Accessible Transit Routing

Routing logic for an accessible transit app: find the **flattest** route between two
points instead of the shortest one.

## How it works

`SimpleFlattestRouteFinder` runs Dijkstra's algorithm over a graph where each edge
(street segment) carries an **elevation gain** and a **slope**:

- The route minimizes **total elevation gain**.
- Any edge steeper than a configurable **max slope** (`setMaxSlope`) is skipped, so the
  route never includes a hill above that limit. This matters for wheelchair users and
  anyone with mobility needs.
- Returns the route as a list of node IDs, or an empty list if no route fits the limit.

## Run the tests

```bash
./gradlew test
```

## Origin

The routing core was first written in March 2026 alongside UW CSE 373 (Data Structures
& Algorithms) and copied here as the starting point for the transit app.
