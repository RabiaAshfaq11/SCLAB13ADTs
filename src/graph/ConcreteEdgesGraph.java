package graph;

import java.util.*;

/** Graph represented by a set of labels and a list of immutable edges. */
public class ConcreteEdgesGraph implements Graph<String> {
    private final Set<String> vertices = new HashSet<>();
    private final List<Edge> edges = new ArrayList<>();

    // AF: vertices and edges represent a directed weighted graph.
    // RI: both collections are non-null; labels are non-null; each edge has
    // non-null endpoints in vertices, positive weight, and no duplicate pair.
    // Rep exposure: fields are private; Edge is immutable; query methods return
    // defensive/unmodifiable copies, never the mutable representation.
    public ConcreteEdgesGraph() { checkRep(); }

    private void checkRep() {
        if (vertices == null || edges == null) throw new AssertionError("null representation");
        for (String v : vertices) if (v == null) throw new AssertionError("null vertex");
        Set<String> pairs = new HashSet<>();
        for (Edge e : edges) {
            if (e == null || !vertices.contains(e.getSource()) || !vertices.contains(e.getTarget()) || e.getWeight() <= 0)
                throw new AssertionError("invalid edge");
            if (!pairs.add(e.getSource() + "\u0000" + e.getTarget())) throw new AssertionError("duplicate edge");
        }
    }
    @Override public boolean add(String vertex) {
        Objects.requireNonNull(vertex, "vertex"); boolean added = vertices.add(vertex); checkRep(); return added;
    }
    @Override public int set(String source, String target, int weight) {
        Objects.requireNonNull(source, "source"); Objects.requireNonNull(target, "target");
        if (weight < 0) throw new IllegalArgumentException("weight must be non-negative");
        int old = 0; Edge found = null;
        for (Edge e : edges) if (e.getSource().equals(source) && e.getTarget().equals(target)) { old=e.getWeight(); found=e; break; }
        if (found != null) edges.remove(found);
        if (weight > 0) { vertices.add(source); vertices.add(target); edges.add(new Edge(source,target,weight)); }
        checkRep(); return old;
    }
    @Override public boolean remove(String vertex) {
        Objects.requireNonNull(vertex, "vertex"); if (!vertices.remove(vertex)) return false;
        edges.removeIf(e -> e.getSource().equals(vertex) || e.getTarget().equals(vertex)); checkRep(); return true;
    }
    @Override public Set<String> vertices() { return Collections.unmodifiableSet(new HashSet<>(vertices)); }
    @Override public Map<String,Integer> sources(String target) {
        Objects.requireNonNull(target, "target"); Map<String,Integer> result=new HashMap<>();
        for (Edge e:edges) if (e.getTarget().equals(target)) result.put(e.getSource(),e.getWeight()); return result;
    }
    @Override public Map<String,Integer> targets(String source) {
        Objects.requireNonNull(source, "source"); Map<String,Integer> result=new HashMap<>();
        for (Edge e:edges) if (e.getSource().equals(source)) result.put(e.getTarget(),e.getWeight()); return result;
    }
    @Override public String toString() { return "Vertices=" + new TreeSet<>(vertices) + ", Edges=" + edges; }
}

/** Immutable directed edge, private to the graph representation. */
class Edge {
    private final String source, target; private final int weight;
    // AF: this object represents source -> target with the given weight.
    // RI: source and target are non-null; weight is strictly positive.
    // Rep exposure: all fields are private final immutable values; no mutators.
    Edge(String source, String target, int weight) {
        if (source == null || target == null || weight <= 0) throw new IllegalArgumentException("invalid edge");
        this.source=source; this.target=target; this.weight=weight; checkRep();
    }
    private void checkRep() { if (source==null || target==null || weight<=0) throw new AssertionError("invalid edge"); }
    String getSource(){ return source; } String getTarget(){ return target; } int getWeight(){ return weight; }
    @Override public String toString(){ return source + " -> " + target + " (" + weight + ")"; }
}
