
public class TesteInstanciasGuloso {

    // Executa a heurística em uma instância
    public static void testar(
            String nome,
            Graph graph,
            String origem,
            String destino) {

        System.out.println("\n==================================");
        System.out.println("Instancia: " + nome);
        System.out.println("==================================");

        HeuristicaGulosa gulosa =
                new HeuristicaGulosa(graph);

        // Executa a heurística a partir da origem
        gulosa.run(origem);

        // Obtém o caminho até o destino
        java.util.List<String> caminho =
                gulosa.getPath(destino);

        // Obtém a distância acumulada
        long distancia =
                gulosa.getDistance(destino);

        // Verifica se o destino foi alcançado
        if (caminho.isEmpty()) {

            System.out.println("Destino nao alcancado.");

        } else {

            System.out.println("Caminho encontrado:");
            System.out.println(caminho);

            System.out.println(
                "Distancia acumulada: " + distancia
            );
        }

        System.out.println(
            "Comparacoes: " + gulosa.getComparisons()
        );
    }
}
