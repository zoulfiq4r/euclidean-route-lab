package m1TSP2026;

import java.util.Objects;

/**
 * Pairs a city node with an integer priority for use in Prim's algorithm.
 * Entries are ordered by priority and identified by their underlying node.
 */
public class NodePrioQ implements Comparable<NodePrioQ> {
    private final NodeInPlane node;
    private int priority;

    /**
     * Creates a new priority queue entry for the given node.
     *
     * @param node     the city node to store (must not be null)
     * @param priority the initial priority value
     */
    public NodePrioQ(NodeInPlane node, int priority) {
        this.node = Objects.requireNonNull(node, "node cannot be null");
        this.priority = priority;
    }

    /**
     * Returns the city node associated with this entry.
     *
     * @return the city node
     */
    public NodeInPlane getNode() {
        return node;
    }

    /**
     * Returns the current priority of this entry.
     *
     * @return the priority value
     */
    public int getPriority() {
        return priority;
    }

    /**
     * Updates the priority of this entry.
     *
     * @param priority the new priority value
     */
    public void setPriority(int priority) {
        this.priority = priority;
    }

    /**
     * Compares this entry with another based on their integer priorities.
     *
     * @param other the entry to compare against
     * @return a negative integer, zero, or a positive integer as this priority
     *         is less than, equal to, or greater than the other priority
     */
    @Override
    public int compareTo(NodePrioQ other) {
        return Integer.compare(this.priority, other.priority);
    }

    /**
     * Checks equality based solely on the wrapped city node, ignoring priority.
     *
     * @param o the object to compare with
     * @return true if both entries wrap the same city node
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof NodePrioQ other)) return false;
        return Objects.equals(this.node, other.node);
    }

    /**
     * Computes the hash code from the wrapped city node.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(node);
    }

    /**
     * Returns a readable representation of the node and its priority.
     *
     * @return formatted string {@code (node, prio=priority)}
     */
    @Override
    public String toString() {
        return "(" + node + ", prio=" + priority + ")";
    }
}