package graph;

import java.util.Map;
import java.util.Set;

/** Mutable weighted directed graph with immutable vertex labels. */
public interface Graph<L> {
    /** Creates a new empty graph. This lab implements String labels. */
    @SuppressWarnings("unchecked")
    public static <L> Graph<L> empty() { return (Graph<L>) new ConcreteEdgesGraph(); }
    boolean add(L vertex);
    int set(L source, L target, int weight);
    boolean remove(L vertex);
    Set<L> vertices();
    Map<L, Integer> sources(L target);
    Map<L, Integer> targets(L source);
}
