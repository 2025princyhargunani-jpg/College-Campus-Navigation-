import java.util.*;

class Edge {
    int destination;
    int distance;

    Edge(int destination, int distance) {
        this.destination = destination;
        this.distance = distance;
    }
}

class CampusGraph {
    private ArrayList<String> locations;
    private ArrayList<ArrayList<Edge>> adjList;

    CampusGraph() {
        locations = new ArrayList<>();
        adjList = new ArrayList<>();
    }

    void addLocation(String name) {
        if (locations.contains(name)) {
            System.out.println("Location already exists!");
            return;
        }

        locations.add(name);
        adjList.add(new ArrayList<>());

        System.out.println("Location added successfully!");
    }

    int getIndex(String name) {
        return locations.indexOf(name);
    }

    void connectLocations(String source, String destination,
                          int distance) {

        int u = getIndex(source);
        int v = getIndex(destination);

        if (u == -1 || v == -1) {
            System.out.println("One or both locations not found!");
            return;
        }

0       if (distance <= 0) {
            System.out.println("Distance must be positive!");
            return;
        }

        if (u == v) {
            System.out.println("A location cannot connect to itself!");
            return;
        }

        for (Edge e : adjList.get(u)) {
            if (e.destination == v) {
                System.out.println("Connection already exists!");
                return;
            }
        }

        adjList.get(u).add(new Edge(v, distance));
        adjList.get(v).add(new Edge(u, distance));

        System.out.println("Locations connected successfully!");
    }

    void displayLocations() {
        if (locations.isEmpty()) {
            System.out.println("No locations available!");
            return;
        }

        System.out.println("\n--- CAMPUS LOCATIONS ---");

        for (int i = 0; i < locations.size(); i++) {
            System.out.println((i + 1) + ". " + locations.get(i));
        }
    }

    void displayConnections() {
        if (locations.isEmpty()) {
            System.out.println("No locations available!");
            return;
        }

        System.out.println("\n--- CAMPUS CONNECTIONS ---");

        boolean found = false;

        for (int i = 0; i < locations.size(); i++) {
            for (Edge e : adjList.get(i)) {
                if (i < e.destination) {
                    System.out.println(
                        locations.get(i) + " <--> "
                        + locations.get(e.destination)
                        + " : " + e.distance + " metres"
                    );
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No connections available!");
        }
    }

    void searchLocation(String name) {
        int index = getIndex(name);

        if (index == -1) {
            System.out.println("Location not found!");
        } else {
            System.out.println("Location found: " + locations.get(index));
        }
    }

    void findShortestPath(String source, String destination) {

        int start = getIndex(source);
        int end = getIndex(destination);

        if (start == -1 || end == -1) {
            System.out.println("Invalid location name!");
            return;
        }

        int n = locations.size();

        int[] distance = new int[n];
        int[] parent = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(distance, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        distance[start] = 0;

        PriorityQueue<int[]> pq =
            new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        pq.add(new int[]{start, 0});

        while (!pq.isEmpty()) {

            int[] currentNode = pq.poll();
            int u = currentNode[0];

            if (visited[u]) {
                continue;
            }

            visited[u] = true;

            if (u == end) {
                break;
            }

            for (Edge edge : adjList.get(u)) {

                int v = edge.destination;
                int weight = edge.distance;

                if (!visited[v]
                    && distance[u] != Integer.MAX_VALUE
                    && distance[u] + weight < distance[v]) {

                    distance[v] = distance[u] + weight;
                    parent[v] = u;

                    pq.add(new int[]{v, distance[v]});
                }
            }
        }

        if (distance[end] == Integer.MAX_VALUE) {
            System.out.println("No path exists between these locations!");
            return;
        }

        ArrayList<Integer> path = new ArrayList<>();

        for (int v = end; v != -1; v = parent[v]) {
            path.add(v);
        }

        Collections.reverse(path);

        System.out.println("\n--- SHORTEST ROUTE ---");

        for (int i = 0; i < path.size(); i++) {
            System.out.print(locations.get(path.get(i)));

            if (i < path.size() - 1) {
                System.out.print(" -> ");
            }
        }

        System.out.println("\nTotal Distance: "
                           + distance[end] + " metres");
    }

    void displayDistance(String source, String destination) {

        int u = getIndex(source);
        int v = getIndex(destination);

        if (u == -1 || v == -1) {
            System.out.println("Location not found!");
            return;
        }

        for (Edge e : adjList.get(u)) {
            if (e.destination == v) {
                System.out.println("Distance between "
                        + source + " and " + destination
                        + " is " + e.distance + " metres.");
                return;
            }
        }

        System.out.println("These locations are not directly connected!");
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CampusGraph campus = new CampusGraph();

        int choice = 0;

        campus.addLocation("Main Gate");
        campus.addLocation("Library");
        campus.addLocation("Canteen");
        campus.addLocation("Auditorium");
        campus.addLocation("Computer Department");
        campus.addLocation("Admin Office");

        campus.connectLocations("Main Gate", "Library", 100);
        campus.connectLocations("Main Gate", "Canteen", 150);
        campus.connectLocations("Library", "Auditorium", 80);
        campus.connectLocations("Library", "Computer Department", 120);
        campus.connectLocations("Canteen", "Auditorium", 100);
        campus.connectLocations("Auditorium", "Admin Office", 90);
        campus.connectLocations("Computer Department", "Admin Office", 70);

        do {

            System.out.println("\n===== COLLEGE CAMPUS NAVIGATION =====");
            System.out.println("1. Add Campus Location");
            System.out.println("2. Connect Two Locations");
            System.out.println("3. Display All Locations");
            System.out.println("4. Display Campus Connections");
            System.out.println("5. Find Shortest Path");
            System.out.println("6. Search Location");
            System.out.println("7. Display Direct Distance");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter location name: ");
                    String name = sc.nextLine().trim();

                    if (name.isEmpty()) {
                        System.out.println("Location name cannot be empty!");
                    } else {
                        campus.addLocation(name);
                    }
                    break;

                case 2:
                    System.out.print("Enter source location: ");
                    String source = sc.nextLine().trim();

                    System.out.print("Enter destination location: ");
                    String destination = sc.nextLine().trim();

                    System.out.print("Enter distance in metres: ");

                    try {
                        int distance = Integer.parseInt(sc.nextLine());
                        campus.connectLocations(
                            source, destination, distance
                        );
                    } catch (NumberFormatException e) {
                        System.out.println("Enter a valid distance!");
                    }
                    break;

                case 3:
                    campus.displayLocations();
                    break;

                case 4:
                    campus.displayConnections();
                    break;

                case 5:
                    System.out.print("Enter starting location: ");
                    String start = sc.nextLine().trim();

                    System.out.print("Enter destination location: ");
                    String end = sc.nextLine().trim();

                    campus.findShortestPath(start, end);
                    break;

                case 6:
                    System.out.print("Enter location to search: ");
                    String search = sc.nextLine().trim();

                    campus.searchLocation(search);
                    break;

                case 7:
                    System.out.print("Enter first location: ");
                    String first = sc.nextLine().trim();

                    System.out.print("Enter second location: ");
                    String second = sc.nextLine().trim();

                    campus.displayDistance(first, second);
                    break;

                case 8:
                    System.out.println(
                        "Thank you for using Campus Navigation System!"
                    );
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}


