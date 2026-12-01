import java.util.*;

public class HeuristicaGulosa {

    private List<String> vertices;
    private List<List<Edge>> listaAdjacencia;

    private int comparacoes;
    private int retrocessos;

    private int[] pai;          //guarda de onde viemos (vértice anterior no caminho)
    private long[] distancias;  //guarda o custo acumulado do caminho até o vértice
    private boolean[] visitados;

    public HeuristicaGulosa(Graph graph) {
        this.vertices = graph.getVerticesList();
        this.listaAdjacencia = graph.getAdjacencyList();
    }

    //explora a partir da origem até esgotar tudo que dá para alcançar
    public Map<String, Long> run(String startVertex) {
        return explorar(startVertex, null);
    }

    //explora a partir da origem e para assim que chegar ao destino
    public Map<String, Long> run(String startVertex, String destination) {
        return explorar(startVertex, destination);
    }

    private Map<String, Long> explorar(String startVertex, String destination) {

        int indiceOrigem = vertices.indexOf(startVertex);

        if (indiceOrigem == -1) {
            throw new IllegalArgumentException(
                    "Vértice não encontrado: " + startVertex
            );
        }

        int indiceDestino = -1;

        if (destination != null) {
            indiceDestino = vertices.indexOf(destination);

            if (indiceDestino == -1) {
                throw new IllegalArgumentException(
                        "Vértice não encontrado: " + destination
                );
            }
        }

        int n = vertices.size();

        comparacoes = 0;
        retrocessos = 0;

        pai = new int[n];
        distancias = new long[n];
        visitados = new boolean[n];

        Arrays.fill(pai, -1);
        Arrays.fill(distancias, Long.MAX_VALUE);

        int[] pilha = new int[n];
        int topo = 0;

        Map<String, Long> resultado = new LinkedHashMap<>();

        distancias[indiceOrigem] = 0;
        entrar(indiceOrigem, pilha, topo++, resultado);

        while (topo > 0) {

            int atual = pilha[topo - 1];

            if (atual == indiceDestino) {
                break;
            }

            Edge escolhida = escolherMelhorAresta(atual);

            if (escolhida == null) {
                //volta para o vértice anterior
                topo--;
                retrocessos++;
                continue;
            }

            int proximo = escolhida.neighborIndex;

            pai[proximo] = atual;
            distancias[proximo] = distancias[atual] + escolhida.weight;

            entrar(proximo, pilha, topo++, resultado);
        }

        return resultado;
    }

    //marca o vértice como visitado e empilha
    private void entrar(int vertice, int[] pilha, int posicao, Map<String, Long> resultado) {

        visitados[vertice] = true;
        pilha[posicao] = vertice;

        resultado.put(vertices.get(vertice), distancias[vertice]);
    }

    //olha só as arestas do vértice e devolve a de menor peso que leva a um vértice não visitado (null se não houver)
    private Edge escolherMelhorAresta(int vertice) {

        List<Edge> vizinhos = listaAdjacencia.get(vertice);

        if (vizinhos == null) {
            return null;
        }

        Edge melhor = null;

        for (Edge edge : vizinhos) {

            int vizinho = edge.neighborIndex;

            if (vizinho < 0 || vizinho >= visitados.length || visitados[vizinho]) {
                continue;
            }

            if (melhor == null) {
                melhor = edge;
            } else {
                comparacoes++; //comparação entre pesos de candidatos
                if (edge.weight < melhor.weight) { //se empatar cata o primeiro da lista
                    melhor = edge;
                }
            }
        }

        return melhor;
    }

    //retorna o caminho da origem até um destino (vazio se o vértice não foi alcançado)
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

    //retorna a distância acumulada do caminho até o destino (Long MAX_VALUE se não foi alcançado)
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

    //quantas vezes a busca voltou atrás por causa de um caminho invalido
    public int getBacktracks() {
        return retrocessos;
    }
}