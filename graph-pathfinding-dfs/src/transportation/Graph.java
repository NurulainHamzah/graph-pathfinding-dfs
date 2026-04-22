// Importing the necessary classes from the java.util package
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Graph class representing the graph structure
public class Graph {
    private Map<String, City> cityMap;
    private Map<String, List<City>> adjacencyList;

    public Graph() {
        cityMap = new HashMap<>();
        adjacencyList = new HashMap<>();
    }

    // Method to add a city to the graph
    public City addCity(String name, String code) {
        City city = new City(name, code, 0);
        cityMap.put(code, city);
        return city;
    }

    // Method to add an edge between two cities with a distance
    public void addEdge(String sourceCode, String destinationCode, int distance) {
        City source = cityMap.get(sourceCode);
        City destination = cityMap.get(destinationCode);

        source.setDistance(distance);
        destination.setDistance(distance);

        adjacencyList.computeIfAbsent(sourceCode, k -> new ArrayList<>()).add(destination);
    }

    // Method to get the adjacent vertices of a city
    public List<City> getAdjacentVertices(String vertexCode) {
        return adjacencyList.getOrDefault(vertexCode, new ArrayList<>());
    }

    // Method to display the graph
    public void displayGraph() {
        System.out.println("\nCity Transportation System:");

        for (String sourceCode : adjacencyList.keySet()) {
            City source = cityMap.get(sourceCode);
            System.out.print(source.getName() + " (" + source.getCode() + ") -> ");

            List<City> destinations = adjacencyList.get(sourceCode);
            int numDestinations = destinations.size();

            for (int i = 0; i < numDestinations; i++) {
                City destination = destinations.get(i);
                System.out.print(destination.getName() + " (" + destination.getCode() + ") " +
                        destination.getDistance() + "km");

                if (i < numDestinations - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    // Method to get the city map
    public Map<String, City> getCityMap() {
        return cityMap;
    }
}
