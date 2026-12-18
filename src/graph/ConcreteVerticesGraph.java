package graph;

import java.util.*;

/** Graph represented as a list of Vertex objects, each storing its incident edges. */
public class ConcreteVerticesGraph implements Graph<String> {
    private final List<Vertex> vertices = new ArrayList<>();
    // AF: each Vertex label is a graph vertex; its outgoing/incoming maps define
    // all directed weighted edges. RI: list non-null, labels unique/non-null,
    // and every endpoint in each adjacency map is an existing vertex with a
    // strictly positive weight. Rep exposure: private list; Vertex owns private
    // maps; public queries return copies/unmodifiable sets.
    public ConcreteVerticesGraph(){ checkRep(); }
    private void checkRep(){
        if(vertices==null) throw new AssertionError("null vertices");
        Set<String> labels=new HashSet<>(); for(Vertex v:vertices) if(v==null || !labels.add(v.getLabel())) throw new AssertionError("invalid/duplicate vertex");
        for(Vertex v:vertices){ for(Map.Entry<String,Integer> e:v.getTargets().entrySet()) if(!labels.contains(e.getKey()) || e.getValue()==null || e.getValue()<=0) throw new AssertionError("invalid target edge");
            for(Map.Entry<String,Integer> e:v.getSources().entrySet()) if(!labels.contains(e.getKey()) || e.getValue()==null || e.getValue()<=0) throw new AssertionError("invalid source edge"); }
    }
    private Vertex find(String label){ for(Vertex v:vertices) if(v.getLabel().equals(label)) return v; return null; }
    @Override public boolean add(String vertex){ Objects.requireNonNull(vertex,"vertex"); if(find(vertex)!=null)return false; vertices.add(new Vertex(vertex)); checkRep(); return true; }
    @Override public int set(String source,String target,int weight){
        Objects.requireNonNull(source,"source"); Objects.requireNonNull(target,"target"); if(weight<0)throw new IllegalArgumentException("weight must be non-negative");
        Vertex s=find(source), t=find(target); int old=s==null?0:s.targetWeight(target);
        if(weight==0){ if(s!=null)s.removeTarget(target); if(t!=null)t.removeSource(source); }
        else { if(s==null){add(source);s=find(source);} if(t==null){add(target);t=find(target);} s.putTarget(target,weight); t.putSource(source,weight); }
        checkRep(); return old;
    }
    @Override public boolean remove(String vertex){ Objects.requireNonNull(vertex,"vertex"); Vertex v=find(vertex); if(v==null)return false;
        for(Vertex other:vertices){ other.removeTarget(vertex); other.removeSource(vertex); } vertices.remove(v); checkRep(); return true; }
    @Override public Set<String> vertices(){ Set<String> result=new HashSet<>(); for(Vertex v:vertices)result.add(v.getLabel()); return Collections.unmodifiableSet(result); }
    @Override public Map<String,Integer> sources(String target){ Objects.requireNonNull(target,"target"); Vertex v=find(target); return v==null?new HashMap<>():v.getSources(); }
    @Override public Map<String,Integer> targets(String source){ Objects.requireNonNull(source,"source"); Vertex v=find(source); return v==null?new HashMap<>():v.getTargets(); }
    @Override public String toString(){ List<String> labels=new ArrayList<>(vertices()); Collections.sort(labels); List<String> es=new ArrayList<>(); for(String s:labels) for(Map.Entry<String,Integer> e:new TreeMap<>(targets(s)).entrySet()) es.add(s+" -> "+e.getKey()+" ("+e.getValue()+")"); return "Vertices="+labels+", Edges="+es; }
}

/** Mutable internal vertex with private incoming and outgoing adjacency maps. */
class Vertex {
    private final String label; private final Map<String,Integer> sources=new HashMap<>(), targets=new HashMap<>();
    // AF: label is the vertex; sources/targets describe incoming/outgoing edges.
    // RI: label non-null; maps non-null; keys non-null; weights positive.
    // Rep exposure: private maps, no map references returned; getters copy maps.
    Vertex(String label){ if(label==null)throw new IllegalArgumentException("null label"); this.label=label; checkRep(); }
    private void checkRep(){ if(label==null||sources==null||targets==null)throw new AssertionError("invalid vertex"); for(Integer w:sources.values())if(w==null||w<=0)throw new AssertionError("invalid weight"); for(Integer w:targets.values())if(w==null||w<=0)throw new AssertionError("invalid weight"); }
    String getLabel(){return label;} Map<String,Integer> getSources(){return new HashMap<>(sources);} Map<String,Integer> getTargets(){return new HashMap<>(targets);}
    int targetWeight(String target){return targets.getOrDefault(target,0);} void putTarget(String target,int weight){targets.put(target,weight);checkRep();} void putSource(String source,int weight){sources.put(source,weight);checkRep();}
    void removeTarget(String target){targets.remove(target);} void removeSource(String source){sources.remove(source);}
    @Override public String toString(){return label+" in="+sources+" out="+targets;}
}
