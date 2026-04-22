// #1
// Part (i) Finding a Path using Depth-First Search (DFS)

// Importing classes from the java.util package
import java.util.List;
import java.util.Scanner;

// Main class to execute the program
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter the number of vertices in the graph
        System.out.print("Enter the number of vertices in the graph: ");
        int vertices = scanner.nextInt();

        // Prompt the user to enter the number of edges in the graph
        System.out.print("Enter the number of edges in the graph: ");
        int edges = scanner.nextInt();

        // Create a new Graph instance
        Graph graph = new Graph(vertices);

        // Prompt the user to enter the edges (source destination)
        System.out.println("Enter the edges (source destination):");
        for (int i = 0; i < edges; i++) {
            int source = scanner.nextInt();
            int destination = scanner.nextInt();
            graph.addEdge(source, destination);
        }

        // Create a new PathFinder instance with the graph
        PathFinder pathFinder = new PathFinder(graph);

        // Prompt the user to enter the source vertex
        System.out.print("Enter the source vertex: ");
        int sourceVertex = scanner.nextInt();

        // Prompt the user to enter the destination vertex
        System.out.print("Enter the destination vertex: ");
        int destinationVertex = scanner.nextInt();

        // Find the path using DFS
        List<Integer> path = pathFinder.findPathDFS(sourceVertex, destinationVertex);

        // Print the path if found
        if (path != null) {
            System.out.print("Path: " + sourceVertex + " ");
            for (int vertex : path) {
                System.out.print(vertex + " ");
            }
            System.out.println();
        } else {
            System.out.println("No path found.");
        }
    }
}
