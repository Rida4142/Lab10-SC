package graph;

import java.util.Set;
import java.util.Map;

public interface Graph<L> {

    /** Add a vertex with label L. Returns true if vertex was new. */
    boolean add(L vertex);

    /** Remove vertex. Returns true if vertex existed. */
    boolean remove(L vertex);

    /** Add/update edge from source to target with weight. Returns previous weight (0 if none). */
    int set(L source, L target, int weight);

    /** Returns all vertices in the graph. */
    Set<L> vertices();

    /** Returns map of sources to this target with their weights. */
    Map<L, Integer> sources(L target);

    /** Returns map of targets from this source with their weights. */
    Map<L, Integer> targets(L source);

    /** Return empty graph. */
    static <L> Graph<L> empty() {
        // will implement later in lab
        throw new UnsupportedOperationException();
    }
}
