import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Graph {
    private List<List<Edge>> adjacencyList;
    private List<String> vertices;
    private Map<String, Integer> vertexIndex; //precisa dessa praga pq IndexOf demorava 5 milhoes de anos pra rodar
    private int edgecount;

    public Graph() {
        this.adjacencyList = new ArrayList<>();
        this.vertices = new ArrayList<>();
        this.vertexIndex = new HashMap<>();
        this.edgecount = 0;
    }

    public void addVertex(String vertex) { //adiciona vertice no grafo
        if (!vertexIndex.containsKey(vertex)) {
            vertexIndex.put(vertex, vertices.size());
            vertices.add(vertex);
            adjacencyList.add(new ArrayList<>());
        }
    }

    public void addEdge(String from, String to, int weight) { //adiciona aresta direcional ponderada
        if (from.equals(to) || weight <= 0){ //elimina chamadas invalidas
            System.out.println("Invalid Parameters");
            return;
        }
        Integer fromIndex = vertexIndex.get(from);
        Integer toIndex = vertexIndex.get(to);

        if (fromIndex != null && toIndex != null) { //valida os vertices
            adjacencyList.get(fromIndex).add(new Edge(toIndex, weight));
            edgecount++; //conta uma interacao
        } else {
            System.out.println("Invalid edge: vertices don't exist: " + from + ", " + to);
        }
    }

    public void display() { //mostra de maneira detalhada cada vertice e suas arestas, fiz pra debuggar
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
        return new ArrayList<>(vertices);
    }

    public List<List<Edge>> getAdjacencyList() {
        return new ArrayList<>(adjacencyList);
    }

    public int getEdgecount(){
        return edgecount;
    }
}