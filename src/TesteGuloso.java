
import java.util.Random;

public class TesteGuloso {

    private static final Random random = new Random();

    //para gerar um grafo completo direcionado
    public static Graph gerarGrafoCompleto(int n) {

        Graph graph = new Graph();

        for (int i = 0; i < n; i++) { //vertices
            graph.addVertex(String.valueOf(i));
        }

        for (int i = 0; i < n; i++) { //aretas

            for (int j = 0; j < n; j++) {

                if (i != j) {

                    int weight = random.nextInt(100) + 1;

                    graph.addEdge(
                        String.valueOf(i),
                        String.valueOf(j),
                        weight
                    );
                }
            }
        }

        return graph;
    }

    public static void main(String[] args) {

        int nMax = 100;

        System.out.println("Vertices,Comparacoes");

        for (int n = 4; n <= nMax; n++) {

            Graph graph = gerarGrafoCompleto(n);

            HeuristicaGulosa gulosa =
                    new HeuristicaGulosa(graph);

            gulosa.run("0");

            System.out.println(
                n + "," + gulosa.getComparisons()
            );
        }
    }
}
