package graph;
import static org.junit.Assert.*; import org.junit.Test;
public class ConcreteEdgesGraphTest extends GraphInstanceTest {
 @Override public Graph<String> emptyInstance(){return new ConcreteEdgesGraph();}
 @Test public void testToStringShowsVerticesAndWeightedEdges(){Graph<String> g=emptyInstance();g.set("A","B",6);String s=g.toString();assertTrue(s.contains("A"));assertTrue(s.contains("B"));assertTrue(s.contains("6"));}
}
