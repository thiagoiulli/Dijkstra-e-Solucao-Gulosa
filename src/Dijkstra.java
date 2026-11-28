import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.List;

public class Dijkstra {
    private PriorityQueue<Node> priorityQueue;
    private Map<String, Integer> distMap;
    private Set<Integer> visited;
    private int comparisons = 0;
    private List<String> vertexList;
    private List<List<Edge>> adjacencyListRef;

    class Node implements Comparable<Node> {
        int index;
        int distance;

        public Node(int index, int distance) {
            this.index = index;
            this.distance = distance;
        }

        @Override
        public int compareTo(Node other) {
            comparisons++;
            return Integer.compare(this.distance, other.distance);
        }
    }

    public Dijkstra(Graph graph) {
        priorityQueue = new PriorityQueue<>();
        distMap = new HashMap<>();
        visited = new HashSet<>();
        vertexList = graph.getVerticesList();
        adjacencyListRef = graph.getAdjacencyList();
    }

    public Map<String, Integer> run(String startVertex) {
        int startIndex = getVertexIndex(startVertex);
        if (startIndex == -1) {
            throw new IllegalArgumentException("Vértice não encontrado: " + startVertex);
        }

        // Reseta contadores
        comparisons = 0;
        priorityQueue.clear();
        distMap.clear();
        visited.clear();

        // Inicializa o vértice inicial com distância 0 e apenas ele na fila
        distMap.put(vertexList.get(startIndex), 0);
        priorityQueue.add(new Node(startIndex, 0));

        while (!priorityQueue.isEmpty()) { //enquanto tem vertice pra processar
            Node current = priorityQueue.poll();
            if (visited.contains(current.index)) { //pula se ja viu esse vertice
                continue;
            }
            visited.add(current.index);
            int currentIndex = current.index;
            List<Edge> neighbors = adjacencyListRef.get(currentIndex); //pega os vertices que conseguimos chegar a partir desse vertice
            if (neighbors != null) {
                for (Edge edge : neighbors) {
                    if (edge.neighborIndex >= 0 && edge.neighborIndex < vertexList.size()) { //validacao
                        int currentDistance = distMap.get(vertexList.get(currentIndex));
                        int newDistance = currentDistance + edge.weight; //calcula a nova distancia (Dist passada + peso)
                        Integer existingDistance = distMap.get(vertexList.get(edge.neighborIndex));
                        boolean shouldUpdate;
                        if (existingDistance == null) { //atualiza distancia se ela não existir no mapa das distancias
                            shouldUpdate = true;
                        }
                        else{
                            comparisons++;
                            shouldUpdate = newDistance < existingDistance; //se a nova distancia for menor que a antiga atualiza
                        }
                        if (shouldUpdate){ //atualiza o valor da distancia e atualiza a fila de prioridade
                            distMap.put(vertexList.get(edge.neighborIndex), newDistance);
                            priorityQueue.add(new Node(edge.neighborIndex, newDistance));
                        }
                    }
                }
            }
        }

        Map<String, Integer> result = new HashMap<>();
        for (String vertex : vertexList) { //passa o mapa de distancias pra um hashmap com as distancias em relacao ao vertice escolhido
            Integer distance = distMap.get(vertex);
            if (distance != null && distance != Integer.MAX_VALUE) {
                result.put(vertex, distance);
            }
        }
        return result;
    }

    public int getDistanceBetweenFirstAndLastVertex() { //simplifica pra eu não ter que passar sempre o primeiro vertice e tratar o resultado
        if (vertexList == null || vertexList.isEmpty()) {
            throw new IllegalStateException("Lista de vértices está vazia");
        }
        int firstIndex = 0;
        int lastIndex = vertexList.size() - 1;
        String firstVertex = vertexList.get(firstIndex);
        String lastVertex = vertexList.get(lastIndex);

        if (firstVertex.equals(lastVertex)) {
            return 0;
        }

        Map<String, Integer> distances = run(firstVertex); //chama a funcao que roda pra todos os vertices
        Integer distance = distances.get(lastVertex); //extrai somente a distancia do ultimo vertice
        if (distance == null || distance == Integer.MAX_VALUE) {
            throw new IllegalStateException(
                    "Não existe caminho entre os vértices de índices " + firstIndex + " e " + lastIndex);
        }
        return distance;
    }

    private int getVertexIndex(String vertex) {
        int index = vertexList.indexOf(vertex);
        if (index == -1) {
            throw new IllegalArgumentException("Vértice não encontrado: " + vertex);
        }
        return index;
    }

    public int getComparisons() {
        return comparisons;
    }
}