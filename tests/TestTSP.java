import java.util.List;
import m1graphs2026.UndirectedGraph;
import m1TSP2026.NodeInPlane;
import m1TSP2026.TSP;


public class TestTSP {
    public static void main(String[] args) {
        // Create three towns forming a triangle with side lengths 3, 4, and 5.
        UndirectedGraph graph = new UndirectedGraph();
        NodeInPlane home = new NodeInPlane(1, graph, 0, 0);
        NodeInPlane b = new NodeInPlane(2, graph, 3, 0);
        NodeInPlane c = new NodeInPlane(3, graph, 3, 4);
        TSP tsp = new TSP(home, b, c);
        // For this 3–4–5 triangle, Prim should select the two shortest sides.
        UndirectedGraph mst = tsp.primMinSpanTree();

        assert mst.nbNodes() == 3 : "Expected all three towns";
        assert mst.nbEdges() == 2 : "Expected two tree edges";
        assert mst.existsEdge(1, 2) : "Missing the side of length 3";
        assert mst.existsEdge(2, 3) : "Missing the side of length 4";

        // The graph stores squared distances: 3² + 4² = 25.
        int totalWeight = mst.getAllEdges().stream()
            .mapToInt(edge -> edge.getWeight())
            .sum();
        assert totalWeight == 25 : "Expected weight 25, got " + totalWeight;

        System.out.println("Prim triangle test passed.");
        // Generate a random tour starting from the hometown (ID 1).
        List<NodeInPlane> tour = tsp.randomHamiltonianCircuit();

        // Both visit orders are valid. Each must end back at home.
        assert tour.equals(List.of(home, b, c, home))
            || tour.equals(List.of(home, c, b, home)) : "Invalid tour";

        // Either direction around the triangle gives 3 + 4 + 5 = 12.
        assert TSP.costReal(tour) == 12.0 : "Expected a distance of 12";

        // All three towns should still belong to the TSP after the tour.
        assert tsp.getNodes().size() == 3 : "The town count changed";

        System.out.println("Random tour test passed.");




        // From home, b is closer (3 units) than c (5 units).
        List<NodeInPlane> nearestTour = tsp.nearestNeighbourHamiltonianCircuit();
        assert nearestTour.equals(List.of(home, b, c, home)) : "Wrong visit order";
        assert TSP.costReal(nearestTour) == 12.0 : "Wrong tour distance";
        System.out.println("Nearest-neighbour test passed.");





        // A unit square has two shortest tours, one in each direction.
        NodeInPlane p = new NodeInPlane(1, graph, 0, 0);
        NodeInPlane q = new NodeInPlane(2, graph, 1, 0);
        NodeInPlane r = new NodeInPlane(3, graph, 1, 1);
        NodeInPlane s = new NodeInPlane(4, graph, 0, 1);

        TSP square = new TSP(p, q, r, s);
        List<NodeInPlane> best = square.optimalHamiltonianCircuit();

        assert best.equals(List.of(p, q, r, s, p))
            || best.equals(List.of(p, s, r, q, p)) : "Expected a perimeter tour";
        assert TSP.costReal(best) == 4.0 : "Expected distance 4";
        System.out.println("Optimal tour test passed.");



        // Build a small tree by hand while Prim is pending.
        UndirectedGraph tree = new UndirectedGraph();
        tree.addEdge(1, 2);
        tree.addEdge(2, 4);
        tree.addEdge(1, 3);

        // DFS starts at home and explores 2's branch before visiting 3.
        var visitOrder = tree.getDFS(1).stream().map(node -> node.getId()).toList();
        assert visitOrder.equals(List.of(1, 2, 4, 3))
            || visitOrder.equals(List.of(1, 3, 2, 4))
            : "Unexpected DFS order: " + visitOrder;
        System.out.println("Tree traversal test passed.");


    }
}