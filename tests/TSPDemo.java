import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;
import m1graphs2026.Edge;
import m1graphs2026.UndirectedGraph;
import m1TSP2026.NodeInPlane;
import m1TSP2026.TSP;

public class TSPDemo {
    public static void main(String[] args) throws IOException {
        // 1. Unit square (n = 4)
        UndirectedGraph graph = new UndirectedGraph();
        TSP square = new TSP(
            new NodeInPlane(1, graph, 0, 0),
            new NodeInPlane(2, graph, 1, 0),
            new NodeInPlane(3, graph, 1, 1),
            new NodeInPlane(4, graph, 0, 1)
        );
        System.out.println("=== Unit Square (n = 4) ===");
        runSmallInstance(square);

        // 2. Random 9-city instance (100x100 grid)
        TSP random9 = new TSP(9, 100);
        System.out.println("\n=== Random-9 (100x100) ===");
        runSmallInstance(random9);

        // Export GraphViz (.gv) files for Random-9
        List<NodeInPlane> optTour9 = random9.optimalHamiltonianCircuit();
        saveTourDot("random9_opt.gv", optTour9, 0.25);
        saveMstDot("random9_mst.gv", random9.primMinSpanTree(), optTour9, 0.25); 
     saveTourDot("random9_mst_tour.gv", random9.spanTreeBasedHamiltonianCircuit(), 0.25);

        // 3. TSPLIB benchmark files from data/
        String[] files = {"att48", "eil51", "berlin52", "eil76", "kroA100"};
        System.out.println("\n=== TSPLIB Benchmarks ===");
        System.out.printf("%-12s %-22s %-28s %-25s%n",
                "Instance", "Random (dist / ms)", "NearestNeighbour (dist / ms)", "SpanningTree (dist / ms)");

        for (String name : files) {
            TSP tsp = TSP.fromDotFile("data/" + name, ".tsp");

            // Optimal is intentionally not run here: it is factorial and would hang.
            TimedResult random = timeStrategy(tsp::randomHamiltonianCircuit);
            TimedResult nearest = timeStrategy(tsp::nearestNeighbourHamiltonianCircuit);
            TimedResult spanningTree = timeStrategy(tsp::spanTreeBasedHamiltonianCircuit);

            if (name.equals("berlin52")) {
                saveTourDot("berlin52_nn.gv", tsp.nearestNeighbourHamiltonianCircuit(), 1.2);
                saveTourDot("berlin52_mst_tour.gv", tsp.spanTreeBasedHamiltonianCircuit(), 1.2);
            }

            System.out.printf("%-12s %10.2f / %7.3f ms   %10.2f / %7.3f ms        %10.2f / %7.3f ms%n",
                    name,
                    random.distance(), random.milliseconds(),
                    nearest.distance(), nearest.milliseconds(),
                    spanningTree.distance(), spanningTree.milliseconds());
        }
    }

    private record TimedResult(double distance, double milliseconds) {
    }

    private static TimedResult timeStrategy(Supplier<List<NodeInPlane>> strategy) {
        long start = System.nanoTime();
        List<NodeInPlane> tour = strategy.get();
        long elapsed = System.nanoTime() - start;
        return new TimedResult(TSP.costReal(tour), elapsed / 1_000_000.0);
    }

    private static void runSmallInstance(TSP tsp) {
        System.out.printf("%-20s %-12s %s%n", "Strategy", "Distance", "Time");
        printTimed("Random", timeStrategy(tsp::randomHamiltonianCircuit));
        printTimed("Nearest neighbour", timeStrategy(tsp::nearestNeighbourHamiltonianCircuit));
        printTimed("Spanning tree", timeStrategy(tsp::spanTreeBasedHamiltonianCircuit));
        printTimed("Optimal", timeStrategy(tsp::optimalHamiltonianCircuit));
    }

    private static void printTimed(String name, TimedResult result) {
        System.out.printf("%-20s %-12.3f %.3f ms%n",
                name, result.distance(), result.milliseconds());
    }

    private static void saveTourDot(String filename, List<NodeInPlane> tour, double scale) throws IOException {
        StringBuilder sb = new StringBuilder("digraph Tour {\n");
        sb.append("  node [shape=circle, style=filled, fillcolor=lightblue, width=0.14, fontsize=6, fixedsize=true];\n");

        for (int i = 0; i < tour.size() - 1; i++) {
            NodeInPlane city = tour.get(i);
            double x = city.getPosition().getX() / scale;
            double y = city.getPosition().getY() / scale;
            sb.append(String.format(Locale.US, "  %d [pos=\"%.2f,%.2f!\"];\n", city.getId(), x, y));
        }

        for (int i = 0; i < tour.size() - 1; i++) {
            sb.append(String.format("  %d -> %d [color=crimson, penwidth=1.4, arrowsize=0.5];\n",
                    tour.get(i).getId(), tour.get(i + 1).getId()));
        }
        sb.append("}\n");
        Files.writeString(Path.of(filename), sb.toString());
    }

    private static void saveMstDot(String filename, UndirectedGraph mst, List<NodeInPlane> cities, double scale) throws IOException {
        StringBuilder sb = new StringBuilder("graph MST {\n");
        sb.append("  node [shape=circle, style=filled, fillcolor=lightblue, width=0.14, fontsize=6, fixedsize=true];\n");

        for (int i = 0; i < cities.size() - 1; i++) {
            NodeInPlane city = cities.get(i);
            double x = city.getPosition().getX() / scale;
            double y = city.getPosition().getY() / scale;
            sb.append(String.format(Locale.US, "  %d [pos=\"%.2f,%.2f!\"];\n", city.getId(), x, y));
        }

        for (Edge e : mst.getAllEdges()) {
            sb.append(String.format("  %d -- %d [color=teal, penwidth=1.8];\n",
                    e.from().getId(), e.to().getId()));
        }
        sb.append("}\n");
        Files.writeString(Path.of(filename), sb.toString());
    }
}