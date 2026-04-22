// Importing the necessary classes from the java.util package
import java.util.ArrayList;
import java.util.List;

// City class representing a city with its name, code, and distance
public class City {
    private String name; // Name of the city
    private String code; // Code of the city
    private int distance; // Distance of the city from its neighboring cities
    private List<String> transportationModes; // List of transportation modes available in the city

    // Constructor to initialize the City object
    public City(String name, String code, int distance) {
        this.name = name;
        this.code = code;
        this.distance = distance;
        this.transportationModes = new ArrayList<>(); // Initialize an empty list for transportation modes
    }

    // Getter method to retrieve the name of the city
    public String getName() {
        return name;
    }

    // Getter method to retrieve the code of the city
    public String getCode() {
        return code;
    }

    // Getter method to retrieve the distance of the city
    public int getDistance() {
        return distance;
    }

    // Setter method to set the distance of the city
    public void setDistance(int distance) {
        this.distance = distance;
    }

    // Method to add a transportation mode to the city
    public void addTransportationMode(String mode) {
        transportationModes.add(mode);
    }
}
