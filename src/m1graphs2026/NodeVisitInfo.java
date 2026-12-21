package m1graphs2026;

/**
 * A class that encapsulates the colour of a node, its predecessor, its discovery and finished timestamps and a static time.
 */
public class NodeVisitInfo {
  private NodeColor colour;
  private Node predecessor;
  private Integer discovery;
  private Integer finished;
  private static int time = 0;

  /**
   * NodeVisitInfo constructor.
   * @param colour NodeColor {WHITE, GRAY, BLACK}.
   * @param predecessor Node predecessor.
   * @param discovery Node discovery time.
   * @param finished Node finish time.
   */
  public NodeVisitInfo(NodeColor colour, Node predecessor, Integer discovery, Integer finished) {
    this.colour = colour;
    this.predecessor = predecessor;
    this.discovery = discovery;
    this.finished = finished;
  }

  /**
   * Gets the NodeVisitInfo color attribute. 
   * @return this.color
   */
  public NodeColor getColour() {
    return colour;
  }

  /**
   * Gets the NodeVisitInfo predecessor attribute.
   * @return this.predecessor
   */
  public Node getPredecessor() {
    return predecessor;
  }

  /**
   * Gets the NodeVisitInfo discovery attribute.
   * @return this.discovery
   */
  public Integer getDiscovery() {
    return discovery;
  }

  /**
   * Gets the NodeVisitInfo finished attribute.
   * @return this.finished
   */
  public Integer getFinished() {
    return finished;
  }

  /**
   * Sets the NodeVisitInfo color attribute. 
   * @param colour New node colour.
   */
  public void setColour(NodeColor colour) {
    this.colour = colour;
  }

  /**
   * Sets the NodeVisitInfo predecessor attribute. 
   * @param predecessor New predecessor node.
   */
  public void setPredecessor(Node predecessor) {
    this.predecessor = predecessor;
  }

  /**
   * Sets the NodeVisitInfo discovery attribute. 
   * @param discovery New discovery timestamp.
   */
  public void setDiscovery(Integer discovery) {
    this.discovery = discovery;
  }

  /**
   * Sets the NodeVisitInfo finished attribute. 
   * @param finished New finishing timestamp.
   */
  public void setFinished(Integer finished) {
    this.finished = finished;
  }

  /**
   * Reset static time value to 0.
   */
  public static void resetTime() {
    time = 0;
  }

  /**
   * Gets the NodeVisitInfo static time attribute. 
   * @return Current static traversal time.
   */
  public static int getTime() {
    return time;
  }

  /**
   * Increments static time value by 1 and returns it.
   * @return Incremented static time.
   */
  public static int incrementTime() {
    return ++time;
  }
}
