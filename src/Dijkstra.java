// --- Dijkstra.java corrigido ---

import java.util.*;

public class Dijkstra {

    private PriorityQueue<Node> priorityQueue;
    private Map<String, Integer> distMap;
    private Set<Integer> visited;
    private int comparisons = 0;
    private List<String> vertexList;
    private List<List<Edge>> adjacencyListRef;

    // Classe interna para armazenar nó com distância e índice
    static class Node implements Comparable<Node> {
        int index;
        int distance;

        public Node(int index, int distance) {
            this.index = index;
            this.distance = distance;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.distance, other.distance);
        }
    }

    // Construtor que recebe o grafo existente
    public Dijkstra(Graph graph) {
        priorityQueue = new PriorityQueue<>();
        distMap = new HashMap<>();
        visited = new HashSet<>();

        // Usa os getters públicos para evitar problemas de acesso
        vertexList = graph.getVerticesList();
        adjacencyListRef = graph.getAdjacencyList();
    }

    // Executa o algoritmo de Dijkstra a partir de um vértice inicial
    public Map<String, Integer> run(String startVertex) {
        int startIndex = getVertexIndex(startVertex);

        if (startIndex == -1) {
            throw new IllegalArgumentException("Vértice não encontrado: " + startVertex);
        }

        // Reseta contadores para nova execução
        comparisons = 0;
        priorityQueue.clear();
        distMap.clear();
        visited.clear();

        // Inicializa o vértice inicial com distância 0 e apenas ele na fila
        distMap.put(vertexList.get(startIndex), 0);
        priorityQueue.add(new Node(startIndex, 0));

        while (!priorityQueue.isEmpty()) {
            Node current = priorityQueue.poll();

            // Se já foi visitado, pula
            if (visited.contains(current.index)) {
                continue;
            }

            visited.add(current.index);
            int currentIndex = current.index;

            // Para cada vizinho do vértice atual
            List<Edge> neighbors = adjacencyListRef.get(currentIndex);

            if (neighbors != null) {  // Adiciona verificação para evitar NullPointerException
                for (Edge edge : neighbors) {
                    comparisons++; // Cada verificação é uma comparação

                    // Valida o índice do vizinho antes de acessar
                    if (edge.neighborIndex >= 0 && edge.neighborIndex < vertexList.size()) {
                        int currentDistance = distMap.get(vertexList.get(currentIndex));
                        int newDistance = currentDistance + 1;

                        // Verifica se a nova distância é menor que a atual
                        Integer existingDistance = distMap.get(vertexList.get(edge.neighborIndex));
                        if (existingDistance == null || newDistance < existingDistance) {
                            distMap.put(vertexList.get(edge.neighborIndex), newDistance);
                            priorityQueue.add(new Node(edge.neighborIndex, newDistance));
                        }
                    }
                }
            }
        }

        // Filtra apenas os vértices alcançáveis (não infinitos)
        Map<String, Integer> result = new HashMap<>();
        for (String vertex : vertexList) {
            Integer distance = distMap.get(vertex);
            if (distance != null && distance != Integer.MAX_VALUE) {
                result.put(vertex, distance);
            }
        }

        return result;
    }

    // Converte nome do vértice para índice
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

    public void resetComparisons() {
        comparisons = 0;
    }
}