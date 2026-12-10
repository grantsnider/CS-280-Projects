package assignments.graphs;

import org.jgrapht.Graph;
import org.jgrapht.graph.SimpleGraph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleWeightedGraph;

public class MapColoring {
    /**
    * Run validation test
    *
    * @param args command-line arguments
    */
    public static void main(String[] args) {
        // Butterfly Graph Example
        SimpleWeightedGraph<String, DefaultEdge> graph = new SimpleWeightedGraph<>(DefaultEdge.class);
        // Five Vertex
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");
        graph.addVertex("E");
        // Six Edges
        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        graph.addEdge("C", "A");
        graph.addEdge("C", "D");
        graph.addEdge("D", "E");
        graph.addEdge("E", "C");
        System.out.println(graph);

        // Non-Planar graph
        Graph<String, DefaultEdge> connectFive = new SimpleGraph<>(DefaultEdge.class);
        for (int i = 1; i <=5; i++) {
            connectFive.addVertex("V" + i);
        }
        for (int i = 1; i <=5; i++) {
            for(int j = i + 1; j <= 5; j++) {
                connectFive.addEdge("V" + i, "V" + j);
            }
        }
        System.out.println(connectFive);

        // Demo Example
        Graph<String, DefaultEdge> states = new SimpleGraph<>(DefaultEdge.class);
        // Four Vertex
        states.addVertex("Indiana");
        states.addVertex("Ohio");
        states.addVertex("Illinois");
        states.addVertex("Michigan");
        // Five Edges
        states.addEdge("Indiana", "Illinois");
        states.addEdge("Indiana", "Ohio");
        states.addEdge("Indiana", "Michigan");
        states.addEdge("Ohio", "Michigan");
        states.addEdge("Ohio", "Illinois");
        System.out.println(states);
    }
}

//java -cp lib/* -ea src/assignments/graphs/MapColoring.java