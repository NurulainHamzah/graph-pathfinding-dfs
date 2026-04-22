// Importing classes from the java.util package
import java.util.ArrayList;
import java.util.List;

// PathFinder class for finding a path using DFS
public class PathFinder {
    private Graph graph;    // Graph instance

    // Constructor to initialize the PathFinder with a graph
    public PathFinder(Graph graph) {
        this.graph = graph;
    }

    // Method to find a path from source to destination using DFS
    public List<Integer> findPathDFS(int source, int destination) {
        boolean[] visited = new boolean[graph.getVertices()];       // Array to keep track of visited vertices
        int[] num = new int[graph.getVertices()];                   // Array to store numbering of vertices
        List<Integer> edges = new ArrayList<>();                    // List to store the edges in the path
        int i = 0;                                                  // Numbering variable

        // Initialize visited and num arrays
        for (int v = 0; v < graph.getVertices(); v++) {
            visited[v] = false;
            num[v] = 0;
        }

        // Perform DFS starting from the source vertex
        if (DFS(source, destination, visited, num, edges, i)) {
            return edges;   // Return the edges if a path is found
        } else {
            return null;    // Return null if no path is found
        }
    }

    // Recursive method to perform DFS and find a path
    private boolean DFS(int vertex, int destination, boolean[] visited, int[] num, List<Integer> edges, int i) {
        visited[vertex] = true;     // Mark the vertex as visited
        num[vertex] = i++;          // Assign a number to the vertex

        // If the destination vertex is reached, return true
        if (vertex == destination) {
            return true;
        }

        // Explore all adjacent vertices
        for (int adjacentVertex : graph.getAdjacentVertices(vertex)) {
            if (!visited[adjacentVertex]) {
                edges.add(adjacentVertex);      // Add the edge to the path
                if (DFS(adjacentVertex, destination, visited, num, edges, i)) {
                    return true;                // If a path is found, return true
                }
                edges.remove(edges.size() - 1);     // Backtrack by removing the edge from the path
            }
        }

        return false;       // Return false if no path is found
    }
}
