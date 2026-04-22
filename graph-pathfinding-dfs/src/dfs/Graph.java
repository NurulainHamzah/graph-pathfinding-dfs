// Importing classes from the java.util package
import java.util.ArrayList;
import java.util.List;

// Graph class representing the graph structure
public class Graph {
    private int vertices;                       // Number of vertices
    private List<Integer>[] adjacencyList;      // Array of lists to store adjacency list for each vertex

    // Constructor to initialize the graph
    public Graph(int vertices) {
        this.vertices = vertices;
        adjacencyList = new ArrayList[vertices];    // Create array of lists
        for (int i = 0; i < vertices; i++) {
            adjacencyList[i] = new ArrayList<>();   // Initialize each list
        }
    }

    // Method to add an edge between two vertices
    public void addEdge(int source, int destination) {
        adjacencyList[source].add(destination);     // Add destination to the adjacency list of source vertex
    }

    // Method to get the adjacent vertices of a vertex
    public List<Integer> getAdjacentVertices(int vertex) {
        return adjacencyList[vertex];
    }

    // Method to get the number of vertices in the graph
    public int getVertices() {
        return vertices;
    }
}
