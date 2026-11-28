import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.io.File;
import java.util.Map;
import java.util.HashMap;

class Graph {
    private List<List<Edge>> adjacencyList;
    private List<String> vertices;
    private Map<String, Integer> vertexIndex; // nome do vértice -> índice (busca em O(1))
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

public class Main {
    public static Graph createCompleteGraph(int n) {
        Random r = new Random();
        Graph g = new Graph();

        for (int i = 0; i < n; i++) {
            String vertex = "V" + i;
            g.addVertex(vertex);
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                String v1 = "V" + i;
                String v2 = "V" + j;
                g.addEdge(v1, v2, r.nextInt(100-1+1) + 1); //numero aleatorio de 1 a 100
                g.addEdge(v2, v1, r.nextInt(100-1+1) + 1);
            }
        }

        return g;
    }

    public static void main(String[] args) {
        Random r = new Random();
        String[] files = {"NY_Dist.txt", "NY_time.txt", "San_Francisco_Dist.txt", "San_Francisco_Time.txt"};
        File f = new File("NY_Dist.txt");
        Graph NyD = new Graph();
        for (int i = 0; i < 264346; i++){
            NyD.addVertex(String.valueOf(i+1)); //Cria todos os vértices
        }
        Scanner s;
        try{
            s = new Scanner(f);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        while (s.hasNextLine()){
            String line = s.nextLine().trim();
            if (line.charAt(0) == 'a'){
                String[] split = line.split(" ");
                NyD.addEdge(split[1], split[2], Integer.parseInt(split[3]));
            }
        }
        Dijkstra dNyD = new Dijkstra(NyD);
        System.out.println(dNyD.getDistanceBetweenFirstAndLastVertex());

        //teste dos grafos de 4 até N vertices.
//        for (int n = 4; n < 1001; n++) {
//            Graph completeGraph = createCompleteGraph(n);
//            if (completeGraph != null) {
////                System.out.println("Grafo Completo com " + n + " vértices:");
////                System.out.println("Numero de arestas:  " + completeGraph.getEdgecount());
////                completeGraph.display();
//                Dijkstra d = new Dijkstra(completeGraph);
//                d.run("V" + r.nextInt(n));
////                System.out.println("Comparacoes: " + d.getComparisons());
////                System.out.println();
//                System.out.println(n + "," + completeGraph.getEdgecount() + ","+ d.getComparisons());
//            }
//        }
    }
}
