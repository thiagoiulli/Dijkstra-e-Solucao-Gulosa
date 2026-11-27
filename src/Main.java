import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

class Graph {
    private List<List<Edge>> adjacencyList;
    private List<String> vertices;

    public Graph() {
        this.adjacencyList = new ArrayList<>();
        this.vertices = new ArrayList<>();
    }

    // Add a new vertex to the graph
    public void addVertex(String vertex) {
        if (!vertices.contains(vertex)) {
            vertices.add(vertex);
            adjacencyList.add(new ArrayList<>());
        }
    }

    // Add a directed edge
    public void addEdge(String from, String to, int weight) {
        int fromIndex = vertices.indexOf(from);
        int toIndex = vertices.indexOf(to);

        if (from.equals(to) || weight <= 0){
            System.out.println("Invalid Parameters");
            return;
        }

        if (fromIndex != -1 && toIndex != -1) {
            adjacencyList.get(fromIndex).add(new Edge(toIndex, weight));
        } else {
            System.out.println("Invalid edge: vertices don't exist");
        }
    }

    // Display the graph in adjacency list format
    public void display() {
        for (int i = 0; i < adjacencyList.size(); i++) {
            StringBuilder edges = new StringBuilder();
            List<Edge> edgeList = adjacencyList.get(i);
            for (Edge edge : edgeList) {
                edges.append(vertices.get(edge.neighborIndex)).append(": ").append(edge.weight).append(", ");
            }
            System.out.println(vertices.get(i) + " -> [" + edges.toString().trim().replaceAll(",$", "") + "]");
        }
    }

    // Get the number of vertices
    public int getVertexCount() {
        return adjacencyList.size();
    }

    // Check if two vertices are connected
    public boolean isConnected(String v1, String v2) {
        int idx1 = vertices.indexOf(v1);
        int idx2 = vertices.indexOf(v2);

        if (idx1 == -1 || idx2 == -1) return false;

        return adjacencyList.get(idx1).contains(idx2);
    }

    // BFS traversal
    public List<String> bfsTraversal(String startVertex) {
        List<String> result = new ArrayList<>();
        boolean[] visited = new boolean[adjacencyList.size()];
        Queue<Integer> queue = new java.util.LinkedList<>();

        int startIndex = vertices.indexOf(startVertex);
        if (startIndex == -1) return result;

        queue.add(startIndex);
        visited[startIndex] = true;

        while (!queue.isEmpty()) {
            int current = queue.remove();
            result.add(vertices.get(current));

            for (Edge edge : adjacencyList.get(current)) {
                if (!visited[edge.neighborIndex]) {
                    visited[edge.neighborIndex] = true;
                    queue.add(edge.neighborIndex);
                }
            }
        }

        return result;
    }

    // DFS traversal (recursive)
    public List<String> dfsTraversal(String startVertex) {
        List<String> result = new ArrayList<>();
        boolean[] visited = new boolean[adjacencyList.size()];

        int startIndex = vertices.indexOf(startVertex);
        if (startIndex == -1) return result; // Vertex not found

        dfsRecursively(startIndex, visited, result);
        return result;
    }


    private void dfsRecursively(int index, boolean[] visited, List<String> result) {
        if (visited[index] || index < 0) return;

        visited[index] = true;
        result.add(vertices.get(index));

        for (Edge edge : adjacencyList.get(index)) {
            dfsRecursively(edge.neighborIndex, visited, result);
        }
    }

    // Get neighbors of a vertex
    public List<Edge> getNeighbors(String vertex) {
        int index = vertices.indexOf(vertex);
        if (index == -1) return new ArrayList<>();

        List<Edge> neighbors = new ArrayList<>();
        for (Edge edge : adjacencyList.get(index)) {
            neighbors.add(edge);
        }
        return neighbors;
    }

    public int getEdgeWeight(String from, String to) {
        int fromIndex = vertices.indexOf(from);
        int toIndex = vertices.indexOf(to);

        if (fromIndex == -1 || toIndex == -1) return 0;

        for (Edge edge : adjacencyList.get(fromIndex)) {
            if (edge.neighborIndex == toIndex) {
                return edge.weight;
            }
        }
        return 0; // Not connected
    }

    // Get vertex at specific index
    public String getVertexAt(int index) {
        if (index >= 0 && index < vertices.size()) {
            return vertices.get(index);
        }
        return null;
    }

    // Getter público para lista de vértices
    public List<String> getVerticesList() {
        return new ArrayList<>(vertices); // Retorna uma cópia para evitar quebras de encapsulamento
    }

    // Getter público para lista de adjacência (retorna cópias para evitar modificações externas)
    public List<List<Edge>> getAdjacencyList() {
        return new ArrayList<>(adjacencyList); // Retorna uma cópia profunda da estrutura
    }

    // Método alternativo: obter vizinhos com pesos se necessário
    public int getEdgeWeight(int fromIndex, int toIndex) {
        // Retorna 1 por padrão (grafo não ponderado)
        return 1;
    }
}

public class Main {
    public static void main(String[] args) {
        Graph g = new Graph();
        g.addVertex("teste1");
        g.addVertex("teste2");
        g.addVertex("teste3");
        g.addVertex("teste4");
        g.addEdge("teste1", "teste2", 1);
        g.addEdge("teste1", "teste3", 1);
        g.addEdge("teste3", "teste4", 1);
        g.display();
        Dijkstra d = new Dijkstra(g);
        d.run("teste1").entrySet().forEach(entry->
                System.out.println(entry.getKey() + " = " + entry.getValue())
        );
    }
}
