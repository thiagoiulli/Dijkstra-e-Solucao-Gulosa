public class Edge {
    int neighborIndex;
    int weight;

    public Edge(int neighbor, int weight) {
        this.neighborIndex = neighbor;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "vertex " + neighborIndex + " (weight: " + weight + ")"; //n sei se ta certo o neighborIndex aqui
    }
}