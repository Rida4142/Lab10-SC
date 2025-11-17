
package graph;

import java.util.*;

/**
 * An implementation of Graph using a HashSet of vertices and a List of edges.
 */
public class ConcreteEdgesGraph implements Graph<String> {

    private final Set<String> vertices = new HashSet<>();
    private final List<Edge> edges = new ArrayList<>();

    // Abstraction function:
    //   AF(vertices, edges) = directed weighted graph with vertices in 'vertices'
    //                         and edges representing connections in 'edges'
    // Representation invariant:
    //   - vertices contains no null
    //   - edges contains no null
    //   - all edge source and target are in vertices
    // Safety from rep exposure:
    //   - return copies of sets/maps
    //   - Edge is immutable except weight, which is updated via controlled methods

    public ConcreteEdgesGraph() {
        checkRep();
    }

    private void checkRep() {
        for (String v : vertices) {
            assert v != null : "vertex is null";
        }
        for (Edge e : edges) {
            assert e != null : "edge is null";
            assert vertices.contains(e.getSource()) : "edge source not in vertices";
            assert vertices.contains(e.getTarget()) : "edge target not in vertices";
        }
    }

    @Override
    public boolean add(String vertex) {
        if (vertex == null) throw new IllegalArgumentException("vertex cannot be null");
        boolean added = vertices.add(vertex);
        checkRep();
        return added;
    }

    @Override
    public boolean remove(String vertex) {
        if (!vertices.contains(vertex)) return false;
        vertices.remove(vertex);
        edges.removeIf(e -> e.getSource().equals(vertex) || e.getTarget().equals(vertex));
        checkRep();
        return true;
    }

    @Override
    public int set(String source, String target, int weight) {
        if (source == null || target == null) throw new IllegalArgumentException("vertex cannot be null");
        if (!vertices.contains(source)) vertices.add(source);
        if (!vertices.contains(target)) vertices.add(target);

        for (Iterator<Edge> it = edges.iterator(); it.hasNext(); ) {
            Edge e = it.next();
            if (e.getSource().equals(source) && e.getTarget().equals(target)) {
                int old = e.getWeight();
                if (weight == 0) it.remove();
                else e.setWeight(weight);
                checkRep();
                return old;
            }
        }

        if (weight > 0) edges.add(new Edge(source, target, weight));
        checkRep();
        return 0;
    }

    @Override
    public Set<String> vertices() {
        return new HashSet<>(vertices);
    }

    @Override
    public Map<String, Integer> sources(String target) {
        Map<String, Integer> map = new HashMap<>();
        for (Edge e : edges) {
            if (e.getTarget().equals(target)) map.put(e.getSource(), e.getWeight());
        }
        return map;
    }

    @Override
    public Map<String, Integer> targets(String source) {
        Map<String, Integer> map = new HashMap<>();
        for (Edge e : edges) {
            if (e.getSource().equals(source)) map.put(e.getTarget(), e.getWeight());
        }
        return map;
    }

    @Override
    public String toString() {
        return "Vertices: " + vertices.toString() + ", Edges: " + edges.toString();
    }

    /**
     * Immutable Edge class for ConcreteEdgesGraph.
     * Internal to the graph.
     */
    public static class Edge {
        private final String source;
        private final String target;
        private int weight;

        public Edge(String source, String target, int weight) {
            if (source == null || target == null || weight < 0)
                throw new IllegalArgumentException("Invalid edge arguments");
            this.source = source;
            this.target = target;
            this.weight = weight;
        }

        public String getSource() { return source; }
        public String getTarget() { return target; }
        public int getWeight() { return weight; }
        public void setWeight(int w) { weight = w; }

        @Override
        public String toString() {
            return "(" + source + "->" + target + ":" + weight + ")";
        }
    }
}
