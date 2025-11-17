package graph;

import static org.junit.Assert.*;

import java.util.*;

import org.junit.Test;

/**
 * Tests for instance methods of Graph<String>.
 *
 * Testing Strategy (Task-01):
 *
 * add(vertex):
 *   - vertex is new
 *   - vertex already exists (duplicate)
 *
 * remove(vertex):
 *   - remove existing vertex with no edges
 *   - remove vertex with incoming edges
 *   - remove vertex with outgoing edges
 *   - remove non-existing vertex
 *
 * set(source, target, weight):
 *   weight > 0:
 *      - add new edge
 *      - update existing edge
 *   weight == 0:
 *      - delete existing edge
 *      - delete non-existing edge
 *
 * vertices():
 *   - empty graph
 *   - graph with several vertices
 *   - after removal
 *
 * sources(target):
 *   - no incoming edges
 *   - one incoming edge
 *   - multiple incoming edges
 *
 * targets(source):
 *   - no outgoing edges
 *   - one outgoing edge
 *   - multiple outgoing edges
 */
public abstract class GraphInstanceTest {

    /** 
     * Each Graph implementation overrides this to provide a new instance.
     */
    protected abstract Graph<String> emptyInstance();

    // ------------------------------------------------------------
    // VERTEX TESTS
    // ------------------------------------------------------------

    @Test
    public void testInitialVerticesEmpty() {
        assertTrue("new graph must have no vertices",
                emptyInstance().vertices().isEmpty());
    }

    @Test
    public void testAddNewVertex() {
        Graph<String> g = emptyInstance();
        assertTrue(g.add("A"));
        assertTrue(g.vertices().contains("A"));
    }

    @Test
    public void testAddDuplicateVertex() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertFalse("duplicate add must return false", g.add("A"));
        assertEquals(1, g.vertices().size());
    }

    // ------------------------------------------------------------
    // REMOVE TESTS
    // ------------------------------------------------------------

    @Test
    public void testRemoveExistingVertexNoEdges() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertTrue(g.remove("A"));
        assertFalse(g.vertices().contains("A"));
    }

    @Test
    public void testRemoveVertexWithIncomingEdges() {
        Graph<String> g = emptyInstance();
        g.add("A"); g.add("B");
        g.set("B", "A", 3); // B -> A

        assertTrue(g.remove("A"));
        assertFalse(g.vertices().contains("A"));
    }

    @Test
    public void testRemoveVertexWithOutgoingEdges() {
        Graph<String> g = emptyInstance();
        g.add("A"); g.add("B");
        g.set("A", "B", 4); // A -> B

        assertTrue(g.remove("A"));
        assertFalse(g.vertices().contains("A"));
    }

    @Test
    public void testRemoveNonExistingVertex() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertFalse(g.remove("B"));
    }

    // ------------------------------------------------------------
    // SET EDGE TESTS
    // ------------------------------------------------------------

    @Test
    public void testSetNewEdge() {
        Graph<String> g = emptyInstance();
        g.add("A"); g.add("B");

        int prev = g.set("A", "B", 5);
        assertEquals(0, prev);
        assertEquals((Integer) 5, g.targets("A").get("B"));
    }

    @Test
    public void testSetUpdateEdge() {
        Graph<String> g = emptyInstance();
        g.add("A"); g.add("B");

        g.set("A", "B", 5);
        int prev = g.set("A", "B", 10);

        assertEquals(5, prev);
        assertEquals((Integer) 10, g.targets("A").get("B"));
    }

    @Test
    public void testSetDeleteExistingEdge() {
        Graph<String> g = emptyInstance();
        g.add("A"); g.add("B");

        g.set("A", "B", 3);
        int prev = g.set("A", "B", 0);

        assertEquals(3, prev);
        assertFalse(g.targets("A").containsKey("B"));
    }

    @Test
    public void testSetDeleteNonExistingEdge() {
        Graph<String> g = emptyInstance();
        g.add("A"); g.add("B");

        int prev = g.set("A", "B", 0);

        assertEquals(0, prev);
        assertTrue(g.targets("A").isEmpty());
    }

    // ------------------------------------------------------------
    // VERTICES()
    // ------------------------------------------------------------

    @Test
    public void testVerticesAfterAddRemove() {
        Graph<String> g = emptyInstance();
        g.add("A"); 
        g.add("B");
        g.remove("A");

        Set<String> expected = new HashSet<>();
        expected.add("B");

        assertEquals(expected, g.vertices());
    }


    // ------------------------------------------------------------
    // SOURCES()
    // ------------------------------------------------------------

    @Test
    public void testSourcesNone() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertTrue(g.sources("A").isEmpty());
    }

    @Test
    public void testSourcesSingle() {
        Graph<String> g = emptyInstance();
        g.add("A"); g.add("B");

        g.set("B", "A", 7);

        assertEquals((Integer) 7, g.sources("A").get("B"));
    }

    @Test
    public void testSourcesMultiple() {
        Graph<String> g = emptyInstance();
        g.add("A"); g.add("B"); g.add("C");

        g.set("B", "A", 3);
        g.set("C", "A", 4);

        Map<String, Integer> s = g.sources("A");
        assertEquals(2, s.size());
        assertEquals((Integer) 3, s.get("B"));
        assertEquals((Integer) 4, s.get("C"));
    }

    // ------------------------------------------------------------
    // TARGETS()
    // ------------------------------------------------------------

    @Test
    public void testTargetsNone() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertTrue(g.targets("A").isEmpty());
    }

    @Test
    public void testTargetsSingle() {
        Graph<String> g = emptyInstance();
        g.add("A"); g.add("B");

        g.set("A", "B", 9);

        assertEquals((Integer) 9, g.targets("A").get("B"));
    }

    @Test
    public void testTargetsMultiple() {
        Graph<String> g = emptyInstance();
        g.add("A"); g.add("B"); g.add("C");

        g.set("A", "B", 1);
        g.set("A", "C", 2);

        Map<String, Integer> t = g.targets("A");
        assertEquals(2, t.size());
        assertEquals((Integer) 1, t.get("B"));
        assertEquals((Integer) 2, t.get("C"));
    }
}
