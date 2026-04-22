// Importing the necessary classes from the java.util package
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

// CityTransportationApp class to handle the user interface and shortest path calculation
public class CityTransportationApp {
    private static Graph graph; // Graph object to store cities and connections
    private static ShortestPathFinder shortestPathFinder; // Object to find the shortest path
    private static List<String> destinationHistory; // List to store destination search history
    private static Map<String, String> durationHistory; // Map to store transportation durations

    public static void main(String[] args) {
        initializeGraph(); // Initialize the graph with cities and connections
        shortestPathFinder = new ShortestPathFinder(graph); // Initialize the shortest path finder
        destinationHistory = new ArrayList<>(); // Initialize the destination search history list
        durationHistory = new HashMap<>(); // Initialize the transportation durations map

        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the City Transportation System!");
        System.out.println("Please enter information of your destination below.");

        String continueChoice = "Y";
        int tripNumber = 1;

        while (continueChoice.equalsIgnoreCase("Y")) {

            System.out.println("\nTrip " + tripNumber);
            System.out.println("Please enter your current city code (e.g., KL): ");
            String sourceCode = getInputCityCode(scanner); // Get the source city code from the user
            System.out.println("Please enter your destination city code (e.g., PG): ");
            String destinationCode = getInputCityCode(scanner); // Get the destination city code from the user

            // Find the shortest path between the source and destination cities
            List<City> shortestPath = shortestPathFinder.findShortestPath(sourceCode, destinationCode);

            if (shortestPath != null) {
                System.out.println("\nGreat! We have found the shortest path for you from " +
                        graph.getCityMap().get(sourceCode).getName() + " to " +
                        graph.getCityMap().get(destinationCode).getName() + ":");
                System.out.println("\nTravel Route:");
                int totalDistance = 0;
                System.out.print(graph.getCityMap().get(sourceCode).getName() + " (" + sourceCode + ")");

                for (City city : shortestPath) {
                    System.out.print(" -> " + city.getName() + " (" + city.getCode() + ") " +
                            city.getDistance() + "km");
                    totalDistance += city.getDistance();
                }
                System.out.println("\n\nTotal Distance: " + totalDistance + "km");
                System.out.println("\nTransportation Duration:");

                // Calculate transportation duration based on average speed assumptions
                int carSpeed = 80; // km/h
                int airplaneSpeed = 500; // km/h
                int trainSpeed = 60; // km/h

                double carDuration = (double) totalDistance / carSpeed;
                double airplaneDuration = (double) totalDistance / airplaneSpeed;
                double trainDuration = (double) totalDistance / trainSpeed;

                int carHours = (int) carDuration;
                int carMinutes = (int) ((carDuration - carHours) * 60);

                int airplaneHours = (int) airplaneDuration;
                int airplaneMinutes = (int) ((airplaneDuration - airplaneHours) * 60);

                int trainHours = (int) trainDuration;
                int trainMinutes = (int) ((trainDuration - trainHours) * 60);

                System.out.printf("Car = %d hours %d minutes%n", carHours, carMinutes);
                System.out.printf("Airplane = %d hours %d minutes%n", airplaneHours, airplaneMinutes);
                System.out.printf("Train = %d hours %d minutes%n", trainHours, trainMinutes);

                // Add the destination to the history
                String destinationInfo = graph.getCityMap().get(sourceCode).getName() + " (" + sourceCode + ")" +
                        " -> " + graph.getCityMap().get(destinationCode).getName() + " (" + destinationCode + ") " +
                        "(" + totalDistance + "km)";
                destinationHistory.add("Trip " + tripNumber + ": " + destinationInfo);

                String durationInfo = "Car = " + carHours + " hours " + carMinutes + " minutes, " +
                        "Airplane = " + airplaneHours + " hours " + airplaneMinutes + " minutes, " +
                        "Train = " + trainHours + " hours " + trainMinutes + " minutes" ;
                durationHistory.put(destinationCode, durationInfo);

            }

            else {
                System.out.println("\nOops! Sorry.");
                System.out.println("There is no path available from " +
                        graph.getCityMap().get(sourceCode).getName() + " to " +
                        graph.getCityMap().get(destinationCode).getName() + ".");
            }

            System.out.println("\nDo you wish to continue looking for other information for another destination?");
            System.out.println("Enter 'Y' for yes or any other key to exit.");
            continueChoice = scanner.nextLine().toUpperCase();
            tripNumber++;
        }

        System.out.println("\n--- Destination Search History ---");
        for (String destination : destinationHistory) {
            System.out.println(destination);
        }

        System.out.println("\nThank you for using the City Transportation System.");
        System.out.println("Have a safe trip!");
    }

    // Method to validate and get the input city code from the user
    private static String getInputCityCode(Scanner scanner) {
        String cityCode;
        do {
            cityCode = scanner.nextLine().toUpperCase();
            if (!graph.getCityMap().containsKey(cityCode)) {
                System.out.println("Invalid city code. Please enter a valid city code: ");
            }
        } while (!graph.getCityMap().containsKey(cityCode));
        return cityCode;
    }

    // Method to initialize the graph with cities and connections
    private static void initializeGraph() {
        graph = new Graph();

        // Add cities
        City kl = graph.addCity("Kuala Lumpur", "KL");
        City ip = graph.addCity("Ipoh", "IP");
        City ka = graph.addCity("Kangar", "KA");
        City pg = graph.addCity("George Town (Penang)", "PG");
        City lg = graph.addCity("Langkawi", "LG");
        City mk = graph.addCity("Malacca City", "MK");
        City sa = graph.addCity("Shah Alam", "SA");
        City pj = graph.addCity("Petaling Jaya", "PJ");
        City sj = graph.addCity("Subang Jaya", "SJ");

        // Add transportation modes for cities
        kl.addTransportationMode("Car");
        kl.addTransportationMode("Airplane");
        kl.addTransportationMode("Train");
        ip.addTransportationMode("Car");
        ip.addTransportationMode("Train");
        ip.addTransportationMode("Airplane");
        ka.addTransportationMode("Car");
        ka.addTransportationMode("Train");
        pg.addTransportationMode("Car");
        pg.addTransportationMode("Train");
        pg.addTransportationMode("Airplane");
        lg.addTransportationMode("Airplane");
        mk.addTransportationMode("Car");
        sa.addTransportationMode("Car");
        pj.addTransportationMode("Car");
        sj.addTransportationMode("Car");

        // Add connections between cities
        graph.addEdge("KL", "IP", 200);
        graph.addEdge("KL", "KA", 550);
        graph.addEdge("KL", "LG", 410);
        graph.addEdge("KL", "MK", 140);
        graph.addEdge("IP", "PG", 180);
        graph.addEdge("IP", "KL", 180);
        graph.addEdge("KA", "PG", 180);
        graph.addEdge("KA", "KL", 550);
        graph.addEdge("PG", "LG", 140);
        graph.addEdge("PG", "IP", 180);
        graph.addEdge("LG", "KL", 410);

        // Display the graph
        graph.displayGraph();
    }
}
