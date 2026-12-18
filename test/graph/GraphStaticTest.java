package graph;
import static org.junit.Assert.*; import java.util.*; import org.junit.Test;
public class GraphStaticTest {
 @Test public void testEmptyVerticesEmpty(){assertEquals(Collections.emptySet(),Graph.empty().vertices());}
 @Test public void testEmptyGraphsAreIndependent(){Graph<String>a=Graph.empty(),b=Graph.empty();a.add("A");assertTrue(b.vertices().isEmpty());}
}
