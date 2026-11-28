
import java.util.*;

public class HeuristicaGulosa {

    private Graph graph;
    private List<String> vertices;
    private List<List<Edge>> listaAdjacencia;

    private int comparacoes;

    private int[] pai;  //guarda a aresta
    private long[] distancias; //guarda o custo 
    private boolean[] visitados;

    class Candidato implements Comparable<Candidato> {
        int origem;
        int destino;
        int peso;

        public Candidato(int origem, int destino, int peso) {
            this.origem = origem;
            this.destino = destino;
            this.peso = peso;
        }

        @Override
        public int compareTo(Candidato outro) {
            comparacoes++;    
            return Integer.compare(this.peso, outro.peso);
        }
    }

    public HeuristicaGulosa(Graph graph) {
        this.graph = graph;
        this.vertices = graph.getVerticesList();
        this.listaAdjacencia = graph.getAdjacencyList();
    }

    public Map<String, Long> run(String startVertex) { //para executar a partir da origem

        int indiceOrigem = vertices.indexOf(startVertex);

        if (indiceOrigem == -1) {
            throw new IllegalArgumentException(
                "Vértice não encontrado: " + startVertex
            );
        }

        int n = vertices.size();

        comparacoes = 0;

        pai = new int[n];
        distancias = new long[n];
        visitados = new boolean[n];

        Arrays.fill(pai, -1);
        Arrays.fill(distancias, Long.MAX_VALUE);

        PriorityQueue<Candidato> filaPrioridade =
                new PriorityQueue<>();

        distancias[indiceOrigem] = 0;
        visitados[indiceOrigem] = true;

        adicionarCandidatos(indiceOrigem, filaPrioridade); //adiciona as arestas que saem da origem

        while (!filaPrioridade.isEmpty()) {

            Candidato atual = filaPrioridade.poll();

            if (visitados[atual.destino]) {
                continue;
            }

            visitados[atual.destino] = true;

            pai[atual.destino] = atual.origem;

            distancias[atual.destino] =
                    distancias[atual.origem] + atual.peso;

            adicionarCandidatos(atual.destino, filaPrioridade);
        }

        Map<String, Long> resultado = new LinkedHashMap<>();

        for (int i = 0; i < n; i++) {

            if (visitados[i]) {
                resultado.put(vertices.get(i), distancias[i]);
            }
        }

        return resultado;
    }

    //adiciona as arestas de um vértice à fila
    private void adicionarCandidatos(
            int vertice,
            PriorityQueue<Candidato> filaPrioridade) {

        List<Edge> vizinhos = listaAdjacencia.get(vertice);

        for (Edge edge : vizinhos) {

            comparacoes++;

            int vizinho = edge.neighborIndex;

            if (!visitados[vizinho]) {

                filaPrioridade.add(
                    new Candidato(vertice, vizinho, edge.weight)
                );
            }
        }
    }

    //retorna o caminho da origem até um destino
    public List<String> getPath(String destination) {

        int indiceDestino = vertices.indexOf(destination);

        if (indiceDestino == -1 || !visitados[indiceDestino]) {
            return new ArrayList<>();
        }

        List<String> caminho = new ArrayList<>();

        int atual = indiceDestino;

        while (atual != -1) {

            caminho.add(vertices.get(atual));
            atual = pai[atual];
        }

        Collections.reverse(caminho);

        return caminho;
    }

    //retorna agora a distância acumulada
    public long getDistance(String destination) {

        int indice = vertices.indexOf(destination);

        if (indice == -1 || !visitados[indice]) {
            return Long.MAX_VALUE;
        }

        return distancias[indice];
    }

    public int getComparisons() {
        return comparacoes;
    }

    public void resetComparisons() {
        comparacoes = 0;
    }
}
