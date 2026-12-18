SE-314 Lab 13 - Abstract Data Type (Graph)

Project: ps2 (Eclipse Java project, Java 8 compatible)
Packages: graph

IMPLEMENTATIONS
1. ConcreteEdgesGraph: HashSet of vertices + ArrayList of immutable Edge objects.
2. ConcreteVerticesGraph: ArrayList of Vertex objects; each Vertex stores incoming and outgoing adjacency maps.

TESTS
GraphStaticTest tests Graph.empty(). GraphInstanceTest contains specification-based tests reused by both implementation test classes.

ECLIPSE
1. Open Eclipse -> File -> Import -> Existing Projects into Workspace.
2. Select the extracted ps2 folder.
3. Ensure JUnit 4 is on the build path (Project -> Properties -> Java Build Path -> Libraries -> Add Library -> JUnit -> JUnit 4).
4. Right-click test/graph -> Run As -> JUnit Test. Enable assertions (-ea) if required by your IDE.

COMMAND LINE
Compile source files: javac -d bin src/graph/*.java
JUnit tests require JUnit 4 and Hamcrest jars on the classpath; use Eclipse for the easiest test run.

NOTE
The original starter included poet files and tests; this lab submission focuses on the Graph ADT tasks specified in Lab 13. Graph.empty() creates the edges-based String implementation and returns it through the generic interface.
