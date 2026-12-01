import java.io.FileNotFoundException;
import java.util.Random;
import java.util.Scanner;
import java.io.File;

public class Main {
        public static Graph createCompleteGraph(int n) { //cria o grafico direcional completo de N vertices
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

    private static Graph carregarGrafo(File f) {
        Graph g = new Graph();
        int n = f.getName().contains("NY") ? 264346 : 321270;
        for (int i = 1; i <= n; i++) g.addVertex(String.valueOf(i));
        try (Scanner s = new Scanner(f)) {
            while (s.hasNextLine()) {
                String line = s.nextLine().trim();
                if (line.isEmpty()) continue;           // evita charAt(0) quebrar
                if (line.charAt(0) == 'a') {
                    String[] p = line.split(" ");
                    g.addEdge(p[1], p[2], Integer.parseInt(p[3]));
                }
            }
        } catch (FileNotFoundException e) { throw new RuntimeException(e); }
        return g;
    }

    private static void CompArquivos(File f) {
        Graph g = carregarGrafo(f);
        System.out.println(f.getName() + ":");

        Dijkstra d = new Dijkstra(g);
        int distD = d.getDistanceBetweenFirstAndLastVertex();
        System.out.println("Dijkstra  -> Distancia: " + distD + " | Comparacoes: " + d.getComparisons());

        String ultimo = g.getVerticesList().get(g.getVerticesList().size() - 1);
        HeuristicaGulosa h = new HeuristicaGulosa(g);
        h.run("1");
        System.out.println("Guloso    -> Distancia: " + h.getDistance(ultimo)
                + " | Comparacoes: " + h.getComparisons());
        System.out.println();
    }

    public static void main(String[] args) {
        Random r = new Random();
        String[] files = {"NY_Dist.txt", "NY_time.txt", "San_Francisco_Dist.txt", "San_Francisco_Time.txt"};

        //comparacoes em cada arquivo
        for (String file : files){
            File f = new File("src/"+file);
            CompArquivos(f);
        }

        //teste dos grafos de 4 até N vertices.
        System.out.println("vertices,arestas,dijkstra,guloso");
        for (int n = 4; n <= 1000; n++) {
            Graph completeGraph = createCompleteGraph(n);
            String origem = "V" + r.nextInt(n);

            Dijkstra d = new Dijkstra(completeGraph);
            d.run(origem);

            HeuristicaGulosa h = new HeuristicaGulosa(completeGraph);
            h.run(origem);

            System.out.println(n + "," + completeGraph.getEdgecount() + "," + d.getComparisons() + "," + h.getComparisons());
        
        }
    }
 }
 
