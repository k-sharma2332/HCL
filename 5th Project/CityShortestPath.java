import java.util.*;

class Edge {
    String destination;
    int distance;

    public Edge(String destination, int distance) {
        this.destination = destination;
        this.distance = distance;
    }
}

class Node {
    String city;
    int distance;

    public Node(String city, int distance) {
        this.city = city;
        this.distance = distance;
    }
}

public class CityShortestPath {
    private final Map<String, List<Edge>> graph;

    public CityShortestPath() {
        graph = new HashMap<>();
    }

    public void addRoad(String source, String destination, int distance) {
        graph.putIfAbsent(source, new ArrayList<>());
        graph.putIfAbsent(destination, new ArrayList<>());
        graph.get(source).add(new Edge(destination, distance));
        graph.get(destination).add(new Edge(source, distance));
    }

    public void findShortestPath(String start, String end) {
        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> previous = new HashMap<>();

        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(node -> node.distance));

        for (String city : graph.keySet()) {
            distances.put(city, Integer.MAX_VALUE);
        }

        if (!graph.containsKey(start)) {
            System.out.println("Start city not found.");
            return;
        }

        if (!graph.containsKey(end)) {
            System.out.println("Destination city not found.");
            return;
        }

        distances.put(start, 0);
        pq.offer(new Node(start, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            String currentCity = current.city;
            int currentDistance = current.distance;

            if (currentDistance > distances.get(currentCity)) {
                continue;
            }

            for (Edge edge : graph.getOrDefault(currentCity, Collections.emptyList())) {
                int newDistance = currentDistance + edge.distance;

                if (newDistance < distances.get(edge.destination)) {
                    distances.put(edge.destination, newDistance);
                    previous.put(edge.destination, currentCity);
                    pq.offer(new Node(edge.destination, newDistance));
                }
            }
        }

        if (distances.get(end) == Integer.MAX_VALUE) {
            System.out.println("No path exists.");
            return;
        }

        List<String> path = new ArrayList<>();
        String current = end;

        while (current != null) {
            path.add(current);
            current = previous.get(current);
        }

        Collections.reverse(path);
        System.out.println("\nShortest Distance: " + distances.get(end));
        System.out.println("Shortest Route:");

        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i));
            if (i != path.size() - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        CityShortestPath city = new CityShortestPath();

        city.addRoad("Home", "Market", 2);
        city.addRoad("Home", "Null", 0);
        city.addRoad("Home", "College", 4);
        city.addRoad("Market", "Office", 3);
        city.addRoad("College", "Hospital", 1);
        city.addRoad("Office", "Hospital", 2);

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Source Location:");
        String source = sc.nextLine();

        System.out.println("Enter Destination Location:");
        String destination = sc.nextLine();

        city.findShortestPath(source, destination);
        sc.close();
    }
}