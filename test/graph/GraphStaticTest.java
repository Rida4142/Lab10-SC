package graph;

import static org.junit.Assert.*;

import java.util.Collections;

import org.junit.Test;

/**
 * Tests for static methods of Graph.
 *
 * According to Task-01, we test only the basic behavior of Graph.empty(),
 * ensuring it returns a fresh, empty graph. All instance-method tests are in
 * GraphInstanceTest.
 */
public class GraphStaticTest {
    
    // Testing strategy (Task 1):
    // empty()
    //   - returned graph has no vertices
    //   - each call returns a fresh graph (not shared)
    //   - modifying one empty() graph does not change another

    @Test(expected = AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; 
    }
    
    @Test
    public void testEmptyVerticesEmpty() {
        assertEquals("expected empty() graph to have no vertices",
                Collections.emptySet(), Graph.empty().vertices());
    }
    
    @Test
    public void testEmptyFreshInstance() {
        Graph<String> g1 = Graph.empty();
        Graph<String> g2 = Graph.empty();
        assertNotSame("empty() must return new instance", g1, g2);
    }
    
    @Test
    public void testEmptyGraphsIndependent() {
        Graph<String> g1 = Graph.empty();
        Graph<String> g2 = Graph.empty();
        
        g1.add("A");
        assertTrue("changes in g1 must not affect g2", g2.vertices().isEmpty());
    }

    // TODO: Problem 3.2 tests for other label types.
}
