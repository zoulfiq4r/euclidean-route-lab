package m1TSP2026;
import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import m1graphs2026.UndirectedGraph;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;


public class TSP {
  public static final int DS = 10; // default size ( number of cities)
  public static final int DSZ = 100; // default square size 
  private Set<NodeInPlane> nodes;
  private UndirectedGraph graphHolder;
  
  public TSP(NodeInPlane... nodes){
    this.nodes = new HashSet<>();
      for (NodeInPlane n : nodes){
        this.nodes.add(n);
         if (this.graphHolder == null && n.getGraph() != null){
          this.graphHolder = (UndirectedGraph) n.getGraph();
         }
      }

      if (this.graphHolder == null){
          this.graphHolder = new UndirectedGraph();
      }
        
  }
  public TSP(int size, int squareSize){

    if (size < 0 || squareSize <= 0 || size > squareSize * squareSize){
     throw new IllegalArgumentException("...");
    }
      this.graphHolder = new UndirectedGraph();
      this.nodes = new HashSet<>();

      int id = 1;
      while(this.nodes.size() < size){
       
     NodeInPlane candidate = new NodeInPlane(id, this.graphHolder, squareSize);
      if (this.nodes.add(candidate)) {
         id++; 
      }
      }
    
  }
  public TSP(int size){
    this(size,DSZ);
  }
  public TSP(){
    this(DS,DSZ);
  }
  public Set<NodeInPlane> getNodes(){
    return this.nodes;

  }
  public NodeInPlane getHometown(){

    if (this.nodes == null || this.nodes.isEmpty()) return null;
    NodeInPlane minNode = null;
    for (NodeInPlane n : this.nodes){
      if (n.getId() == 1){
        return n;
      }
      if ( minNode == null || n.getId() < minNode.getId()){
       minNode = n;
      }
    }
    return minNode;
  }

  public static TSP fromDotFile(String filename){

    return fromDotFile(filename, ".gv");
  }

  public static TSP fromDotFile(String filename, String extension){
   
    if (!extension.startsWith(".")) {
    extension = "." + extension;
  }

    String fp = filename + extension;  //fp = full path of the file
    UndirectedGraph sharedGraph = new UndirectedGraph();   //all nodes loaded should share the same graph
    List<NodeInPlane> loaded = new ArrayList<>();

      try (Scanner sc = new Scanner(new File(fp))) {
    while (sc.hasNextLine()) {
      String line = sc.nextLine().trim();       //we trim spaces
      if (line.isEmpty() || !Character.isDigit(line.charAt(0))) {   
        continue;
      }
      String[] parts = line.replaceAll("[^0-9]+", " ").trim().split("\\s+");   // .gv and .tsp 
      if (parts.length >= 3) {
        int id = Integer.parseInt(parts[0]);
        int x = Integer.parseInt(parts[1]);
        int y = Integer.parseInt(parts[2]);
        loaded.add(new NodeInPlane(id, sharedGraph, x, y));
      }
    }
  }
      catch (FileNotFoundException e) {
    throw new IllegalArgumentException("File not found: " + fp, e);
  }
  return new TSP(loaded.toArray(new NodeInPlane[0]));
  }

  /**
 * Builds a minimum spanning tree using Prim's algorithm.
 * Edge weights are squared Euclidean distances.
 *
 * @return a tree containing all towns with their original IDs
 */
public UndirectedGraph primMinSpanTree() {
    UndirectedGraph tree = new UndirectedGraph();
    NodeInPlane home = getHometown();
    if (home == null) {
        return tree;
    }

    // Track unvisited towns and their cheapest connection to the tree.
    Map<NodeInPlane, NodePrioQ> waiting = new HashMap<>();
    Map<NodeInPlane, NodeInPlane> parent = new HashMap<>();
    PriorityQueue<NodePrioQ> queue = new PriorityQueue<>();

    for (NodeInPlane town : nodes) {
        tree.addNode(town.getId());
        NodePrioQ entry = new NodePrioQ(town, Integer.MAX_VALUE);
        waiting.put(town, entry);
    }

    // Start at home. The hometown has no parent.
    NodePrioQ first = waiting.get(home);
    first.setPriority(0);
    queue.add(first);

    while (!queue.isEmpty()) {
        NodePrioQ entry = queue.remove();
        NodeInPlane town = entry.getNode();
        waiting.remove(town);

        // Add the edge that connects this town to the tree.
        NodeInPlane previous = parent.get(town);
        if (previous != null) {
            tree.addEdge(previous.getId(), town.getId(), entry.getPriority());
        }

        // Check whether this town offers a cheaper route to each unvisited town.
        for (NodePrioQ candidate : waiting.values()) {
            NodeInPlane next = candidate.getNode();
            int weight = town.distanceIntSqWith(next);

            if (!parent.containsKey(next) || weight < candidate.getPriority()) {
                // Remove before changing priority so the queue reorders correctly.
                if (parent.containsKey(next)) {
                    queue.remove(candidate);
                }
                candidate.setPriority(weight);
                parent.put(next, town);
                queue.add(candidate);
            }
        }
    }

    return tree;
}

/**
 * Computes the total real Euclidean cost of a given Hamiltonian circuit.
 * If the circuit does not already repeat the starting town at the end,
 * the return distance from the last town back to the first is included.
 *
 * @param hamCirc the list of {@link NodeInPlane} instances forming the circuit
 * @return the total real Euclidean distance of the circuit, or {@code 0.0}
 *         if the list is null or contains at most one node
 */
  public static Double costReal(List<NodeInPlane> hamCirc){
    if (hamCirc == null || hamCirc.size() <= 1) {
    return 0.0;
   }
   double total =  0.0;
   for (int i = 0; i < hamCirc.size() - 1; i++) {
    total += hamCirc.get(i).distanceWith(hamCirc.get(i + 1));
  }
   if (!hamCirc.get(0).equals(hamCirc.get(hamCirc.size() - 1))){
    total += hamCirc.get(hamCirc.size() - 1).distanceWith(hamCirc.get(0));
    }
  return total;
  }
/**
 * Computes the total integer cost (sum of squared Euclidean distances) of a
 * given Hamiltonian circuit. If the circuit does not already repeat the
 * starting town at the end, the return squared distance from the last town
 * back to the first is included.
 *
 * @param hamCirc the list of {@link NodeInPlane} instances forming the circuit
 * @return the total squared Euclidean distance of the circuit, or {@code 0}
 *         if the list is null or contains at most one node
 */
  public static Integer costInt(List<NodeInPlane> hamCirc){
    if (hamCirc == null || hamCirc.size() <= 1){
      return 0;
    }
    int total = 0;
    for (int i = 0  ; i < hamCirc.size() - 1 ; i++ ){
      total += hamCirc.get(i).distanceIntSqWith(hamCirc.get(i + 1));
    }
    if ( !hamCirc.get(0).equals(hamCirc.get(hamCirc.size() - 1)) ){
      total += hamCirc.get(hamCirc.size() - 1).distanceIntSqWith(hamCirc.get(0));
    }
    return total ;
  }

  
  /********************************************************************************* 
  **************************  4.4 Hamiltonian Circuits  ****************************
  **********************************************************************************/

  /**
   * Generates a random Hamiltonian circuit starting and ending at the hometown.
   * The circuit visits each town exactly once in a random order.
   *
   * @return A list of NodeInPlane representing the random Hamiltonian circuit.
   *         The first and last elements of the list are the hometown.
   *         If there are no towns, an empty list is returned.
   */
  public List<NodeInPlane> randomHamiltonianCircuit(){
    // Get the hometown. If there are no towns, return an empty list.
    NodeInPlane hometown = getHometown();
    if (hometown == null) {
      return new ArrayList<>();
    }
    
    //Copy getNodes() into a new ArrayList and remove the hometown from that copy.
    List<NodeInPlane> nodesWithoutHometown = new ArrayList<>(this.nodes);
    nodesWithoutHometown.remove(hometown);
    java.util.Collections.shuffle(nodesWithoutHometown);
    
    // Build the result by adding the hometown, all the shuffled towns, then the hometown again. This gives costReal() the return leg it expects.
    List<NodeInPlane> result = new ArrayList<>();
    result.add(hometown);
    result.addAll(nodesWithoutHometown);
    result.add(hometown);
    return result;
  }
 /**
   * Builds a tour from a preorder traversal of the minimum spanning tree.
   */
  public List<NodeInPlane> spanTreeBasedHamiltonianCircuit() {
    List<NodeInPlane> tour = new ArrayList<>();
    NodeInPlane home = getHometown();
    if (home == null) {
      return tour;
    }

    UndirectedGraph mst = primMinSpanTree();

    Map<Integer, NodeInPlane> byId = new HashMap<>();
    for (NodeInPlane n : this.nodes) {
      byId.put(n.getId(), n);
    }

    // Iterative preorder DFS using a stack
    Set<Integer> visited = new HashSet<>();
    java.util.Deque<Integer> stack = new java.util.ArrayDeque<>();
    stack.push(home.getId());

    while (!stack.isEmpty()) {
      int id = stack.pop();
      if (!visited.add(id)) {
        continue;
      }
      tour.add(byId.get(id));

      List<m1graphs2026.Node> neighbors = mst.getNode(id).getSuccessors();
      for (int i = neighbors.size() - 1; i >= 0; i--) {
        int nextId = neighbors.get(i).getId();
        if (!visited.contains(nextId)) {
          stack.push(nextId);
        }
      }
    }

    tour.add(home);
    return tour;
  }
  
  /**
   * Generates a Hamiltonian circuit using the nearest neighbour heuristic.
   * The circuit starts and ends at the hometown, visiting each town exactly once.
   *
   * @return A list of NodeInPlane representing the nearest neighbour Hamiltonian circuit.
   *         The first and last elements of the list are the hometown.
   *         If there are no towns, an empty list is returned.
   */

  public List<NodeInPlane> nearestNeighbourHamiltonianCircuit() {
    List<NodeInPlane> circuit = new ArrayList<>();
    
    NodeInPlane hometown = getHometown();
    if (hometown == null) {
      return circuit;
    }

    // Work on a copy so visiting towns keeps the original set intact.
    List<NodeInPlane> unvisited = new ArrayList<>(this.nodes);
    unvisited.remove(hometown);
    circuit.add(hometown);

    NodeInPlane current = hometown;
    while (!unvisited.isEmpty()) {
      // Start with the first candidate, then look for a closer town.
      NodeInPlane nearest = unvisited.get(0);
      double nearestDistance = current.distanceWith(nearest);

      for (int i = 1; i < unvisited.size(); i++) {
        NodeInPlane candidate = unvisited.get(i);
        double distance = current.distanceWith(candidate);

        if (distance < nearestDistance) {
          nearest = candidate;
          nearestDistance = distance;
        }
      }

      // Visit the chosen town. The next search starts from here.
      circuit.add(nearest);
      unvisited.remove(nearest);
      current = nearest;
    }

    // Close the tour after every town has been visited.
    circuit.add(hometown);
    
    return circuit;
  }



  /**
   * Create a list of all permutations (lists) of the elements within
   * the given list.
   * 
   * this is a method that professor asked explicity to use
   * source : https://github.com/cloudtrends/semanticdiscoverytoolkit/blob/master/modules/util/src/java/org/sd/util/GeneralUtil.java
   */
  public static <E> List<List<E>> permute(List<E> list1) {
    List<List<E>> result = new ArrayList<List<E>>();

    if (list1 != null) {
      int s1 = list1.size();

      if (s1 > 0) {
        int index = 0;
        for (Iterator<E> it = list1.iterator(); it.hasNext(); ++index) {
          E elt = it.next();
          List<E> list2 = new LinkedList<E>(list1.subList(0, index));
          list2.addAll(list1.subList(index + 1, s1));
          List<List<E>> p2 = permute(list2);

          for (List<E> curList : p2) {
            ((LinkedList<E>)curList).addFirst(elt);
            result.add(curList);
          }
        }
      }
      else {
        result.add(new LinkedList<E>());
      }
    }

    return result;
  }



/**
 * Tries every ordering of the towns and returns a shortest circuit.
 *
 * @return the circuit starting and ending at home, or an empty list
 *         if there are no towns
 */
public List<NodeInPlane> optimalHamiltonianCircuit() {
    NodeInPlane home = getHometown();
    if (home == null) {
        return new ArrayList<>();
    }

    // Keep home fixed and permute the remaining towns.
    List<NodeInPlane> others = new ArrayList<>(getNodes());
    others.remove(home);

    List<NodeInPlane> bestTour = new ArrayList<>();
    double bestCost = Double.POSITIVE_INFINITY;

    for (List<NodeInPlane> order : permute(others)) {
        // Include the return home before measuring the distance.
        List<NodeInPlane> tour = new ArrayList<>();
        tour.add(home);
        tour.addAll(order);
        tour.add(home);

        double cost = costReal(tour);
        if (cost < bestCost) {
            bestCost = cost;
            bestTour = tour;
        }
    }

    return bestTour;
}
}