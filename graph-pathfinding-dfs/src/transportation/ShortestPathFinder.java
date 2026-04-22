// Importing the class from the java.util package
import java.util.*;

// ShortestPathFinder class to calculate the shortest path using Dijkstra's algorithm
public class ShortestPathFinder {
    private Graph graph;

    public ShortestPathFinder(Graph graph) {
        this.graph = graph;
    }

    // Method to find the shortest path between two cities
    public List<City> findShortestPath(String sourceCode, String destinationCode) {
        PriorityQueue<City> queue = new PriorityQueue<>(Comparator.comparingInt(City::getDistance));
        Map<City, Integer> distances = new HashMap<>();
        Map<City, City> previousMap = new HashMap<>();

        // Initialize the distances of all cities to infinity
        for (City city : graph.getCityMap().values()) {
            distances.put(city, Integer.MAX_VALUE);
        }

        // Set the distance of the source city to 0
        City source = graph.getCityMap().get(sourceCode);
        distances.put(source, 0);
        queue.offer(source);

        while (!queue.isEmpty()) {
            City current = queue.poll();

            // If the destination city is reached, return the shortest path
            if (current.getCode().equals(destinationCode)) {
                return constructShortestPath(previousMap, current);
            }

            // Explore the neighboring cities
            for (City neighbor : graph.getAdjacentVertices(current.getCode())) {
                int newDistance = distances.get(current) + neighbor.getDistance();

                // If a shorter path to the neighbor city is found, update the distance and previous city
                if (newDistance < distances.get(neighbor)) {
                    distances.put(neighbor, newDistance);
                    previousMap.put(neighbor, current);
                    queue.offer(neighbor);
                }
            }
        }

        // No path found, or destination is unreachable
        return null;
    }

    // Method to construct the shortest path from the previous map
    private List<City> constructShortestPath(Map<City, City> previousMap, City destination) {
        List<City> path = new ArrayList<>();
        City current = destination;

        // Exclude the source city from the path
        while (current != null && previousMap.containsKey(current)) {
            path.add(0, current);
            current = previousMap.get(current);
        }

        return path;
    }

}
