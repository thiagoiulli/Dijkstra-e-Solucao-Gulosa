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

    private static void CompArquivos(File f){ //pega a distancia minima e a comparacao dos grafos dos arquivos do moodle
        Graph g = new Graph();
        if (f.getName().contains("NY")){
            for (int i = 0; i < 264346; i++){
                g.addVertex(String.valueOf(i+1)); //Cria todos os vértices
            }
        }
        else{
            for (int i = 0; i < 321270; i++){
                g.addVertex(String.valueOf(i+1));
            }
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
                g.addEdge(split[1], split[2], Integer.parseInt(split[3]));
            }
        }
        Dijkstra d = new Dijkstra(g);
        System.out.println(f.getName() + ":");
        System.out.println("Distancia: " + d.getDistanceBetweenFirstAndLastVertex());
        System.out.println("Comparacoes: " + d.getComparisons());
        System.out.println();
    }

    public static void main(String[] args) {
        Random r = new Random();
        String[] files = {"NY_Dist.txt", "NY_time.txt", "San_Francisco_Dist.txt", "San_Francisco_Time.txt"};

        //comparacoes em cada arquivo
        for (String file : files){
            File f = new File(file);
            CompArquivos(f);
        }

        //teste dos grafos de 4 até N vertices.
        for (int n = 4; n < 1001; n++) {
            Graph completeGraph = createCompleteGraph(n);
            if (completeGraph != null) {
//                System.out.println("Grafo Completo com " + n + " vértices:");
//                System.out.println("Numero de arestas:  " + completeGraph.getEdgecount());
//                completeGraph.display();
                Dijkstra d = new Dijkstra(completeGraph);
                d.run("V" + r.nextInt(n));
//                System.out.println("Comparacoes: " + d.getComparisons());
//                System.out.println();
                System.out.println(n + "," + completeGraph.getEdgecount() + ","+ d.getComparisons());
            }
        }
    }
}
