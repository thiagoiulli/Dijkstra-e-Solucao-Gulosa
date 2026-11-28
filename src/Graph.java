import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Graph {
    private List<List<Edge>> adjacencyList;
    private List<String> vertices;
    private Map<String, Integer> vertexIndex;
    private int edgecount;

    public Graph() {
        this.adjacencyList = new ArrayList<>();
        this.vertices = new ArrayList<>();
        this.vertexIndex = new HashMap<>();
        this.edgecount = 0;
    }

    public void addVertex(String vertex) {
        if (!vertexIndex.containsKey(vertex)) {
            vertexIndex.put(vertex, vertices.size());
            vertices.add(vertex);
            adjacencyList.add(new ArrayList<>());
        }
    }

    public void addEdge(String from, String to, int weight) {
        if (from.equals(to) || weight <= 0){
            System.out.println("Invalid Parameters");
            return;
        }
        Integer fromIndex = vertexIndex.get(from);
        Integer toIndex = vertexIndex.get(to);

        if (fromIndex != null && toIndex != null) {
            adjacencyList.get(fromIndex).add(new Edge(toIndex, weight));
            edgecount++;
        } else {
            System.out.println("Invalid edge: vertices don't exist: " + from + ", " + to);
        }
    }

    public void display() {
        for (int i = 0; i < adjacencyList.size(); i++) {
            StringBuilder edges = new StringBuilder();
            for (Edge edge : adjacencyList.get(i)) {
                if (edges.length() > 0) {
                    edges.append(", ");
                }
                edges.append(vertices.get(edge.neighborIndex)).append(": ").append(edge.weight);
            }
            System.out.println(vertices.get(i) + " -> [" + edges + "]");
        }
    }

    public List<String> getVerticesList() {
        return new ArrayList<>(vertices); // Retorna uma cópia para evitar quebras de encapsulamento
    }

    public List<List<Edge>> getAdjacencyList() {
        // Cópia da lista externa; as listas de arestas de cada vértice são compartilhadas
        return new ArrayList<>(adjacencyList);
    }

    public int getEdgecount(){
        return edgecount;
    }
}