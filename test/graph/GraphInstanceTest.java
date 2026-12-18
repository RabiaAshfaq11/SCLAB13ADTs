package graph;
import static org.junit.Assert.*;
import java.util.*;
import org.junit.Test;

/** Specification-based tests shared by both implementations. */
public abstract class GraphInstanceTest {
    // Strategy: test empty/non-empty state, duplicate labels, absent/present
    // removals, edge insertion/update/deletion, automatic endpoint creation,
    // incoming/outgoing queries, and protection against representation exposure.
    public abstract Graph<String> emptyInstance();
    @Test(expected=AssertionError.class) public void testAssertionsEnabled(){ assert false; }
    @Test public void testInitialVerticesEmpty(){ assertEquals(Collections.emptySet(),emptyInstance().vertices()); }
    @Test public void testAddAndDuplicate(){ Graph<String> g=emptyInstance(); assertTrue(g.add("A")); assertFalse(g.add("A")); assertEquals(Collections.singleton("A"),g.vertices()); }
    @Test public void testRemoveVertexAndIncidentEdges(){ Graph<String> g=emptyInstance(); g.set("A","B",4); g.set("C","A",7); assertTrue(g.remove("A")); assertFalse(g.remove("A")); assertEquals(Collections.singleton("B"),g.vertices().contains("B")?Collections.singleton("B"):Collections.emptySet()); assertTrue(g.sources("B").isEmpty()); assertTrue(g.targets("C").isEmpty()); }
    @Test public void testSetAddUpdateDelete(){ Graph<String> g=emptyInstance(); assertEquals(0,g.set("A","B",5)); assertEquals(5,g.set("A","B",9)); assertEquals(Integer.valueOf(9),g.targets("A").get("B")); assertEquals(9,g.set("A","B",0)); assertTrue(g.targets("A").isEmpty()); assertEquals(0,g.set("A","B",0)); }
    @Test public void testSourcesAndTargets(){ Graph<String> g=emptyInstance(); g.set("A","C",2); g.set("B","C",3); g.set("A","D",4); assertEquals(Integer.valueOf(2),g.targets("A").get("C")); assertEquals(Integer.valueOf(4),g.targets("A").get("D")); assertEquals(Integer.valueOf(3),g.sources("C").get("B")); assertEquals(2,g.sources("C").size()); }
    @Test public void testVerticesCannotBeModified(){ Graph<String> g=emptyInstance(); g.add("A"); try {g.vertices().add("B"); fail("set should be unmodifiable");} catch(UnsupportedOperationException expected){} }
    @Test public void testQueriesAreDefensive(){ Graph<String> g=emptyInstance(); g.set("A","B",8); Map<String,Integer> m=g.targets("A"); m.clear(); assertEquals(Integer.valueOf(8),g.targets("A").get("B")); }
    @Test(expected=IllegalArgumentException.class) public void testNegativeWeightRejected(){ emptyInstance().set("A","B",-1); }
    @Test(expected=NullPointerException.class) public void testNullVertexRejected(){ emptyInstance().add(null); }
}
