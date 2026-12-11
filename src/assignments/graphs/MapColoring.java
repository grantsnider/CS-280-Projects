package assignments.graphs;

import org.jgrapht.Graph;
import org.jgrapht.graph.SimpleGraph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleWeightedGraph;
import org.jgrapht.ext.JGraphXAdapter;

import javax.swing.JFrame;
import com.mxgraph.layout.mxCircleLayout;
import com.mxgraph.swing.mxGraphComponent;

import java.util.List;
import java.util.Scanner;

public class MapColoring {

    /**
     * Real world applications, asymptotic runtime, other aglorithms
     * @param graph
     * @param color
     */
    private static void MapColorDisplay(Graph<String, DefaultEdge> graph, String[] color) {
        JGraphXAdapter<String, DefaultEdge> adapter = new JGraphXAdapter<>(graph);
        new mxCircleLayout(adapter).execute(adapter.getDefaultParent());
        for (DefaultEdge edge : graph.edgeSet()) {
            Object[] edgObjects = {adapter.getEdgeToCellMap().get(edge)};
            adapter.setCellStyles("startArrow","classic", edgObjects);
            adapter.setCellStyles("startFill","1", edgObjects);
            adapter.setCellStyles("startSize","12", edgObjects);

            adapter.setCellStyles("endArrow","classic", edgObjects);
            adapter.setCellStyles("endFill","1", edgObjects);
            adapter.setCellStyles("endSize","12", edgObjects);
            int index = 0;
            for(String vertex : graph.vertexSet()) {
                Object cell = adapter.getVertexToCellMap().get(vertex);
                Object[] vertexCell = {cell};
                adapter.setCellStyles("fillColor", color[index % color.length], vertexCell);
                adapter.setCellStyles("fontColor", "#FFFFFF", vertexCell);
                index++;
            }
            
        }
        JFrame frame = new JFrame("Map Color");
        frame.add(new mxGraphComponent(adapter));
        frame.setSize(800, 800);
        frame.setLocation(0, 0);
        frame.setVisible(true);
        // runtime for 4 color or 5 color
    }

    /**
    * Run validation test
    *
    * @param args command-line arguments
    */
    public static void main(String[] args) {
        // Butterfly Graph Example
        Graph<String, DefaultEdge> planarGraph = new SimpleGraph<>(DefaultEdge.class);
        // Five Vertex
        planarGraph.addVertex("A");
        planarGraph.addVertex("B");
        planarGraph.addVertex("C");
        planarGraph.addVertex("D");
        planarGraph.addVertex("E");
        // Six Edges
        planarGraph.addEdge("A", "B");
        planarGraph.addEdge("B", "C");
        planarGraph.addEdge("C", "A");
        planarGraph.addEdge("C", "D");
        planarGraph.addEdge("D", "E");
        planarGraph.addEdge("E", "C");
        System.out.println(planarGraph);

        // Non-Planar graph
        Graph<String, DefaultEdge> nonPlanarGraph = new SimpleGraph<>(DefaultEdge.class);
        for (int i = 1; i <=5; i++) {
            nonPlanarGraph.addVertex("V" + i);
        }
        for (int i = 1; i <=5; i++) {
            for(int j = i + 1; j <= 5; j++) {
                nonPlanarGraph.addEdge("V" + i, "V" + j);
            }
        }
        System.out.println(nonPlanarGraph);

        // Demo Example
        Graph<String, DefaultEdge> statesGraph = new SimpleGraph<>(DefaultEdge.class);
        // Four Vertex
        statesGraph.addVertex("Indiana");
        statesGraph.addVertex("Ohio");
        statesGraph.addVertex("Illinois");
        statesGraph.addVertex("Michigan");
        // Five Edges
        statesGraph.addEdge("Indiana", "Illinois");
        statesGraph.addEdge("Indiana", "Ohio");
        statesGraph.addEdge("Indiana", "Michigan");
        statesGraph.addEdge("Ohio", "Michigan");
        statesGraph.addEdge("Ohio", "Illinois");
        System.out.println(statesGraph);

        String[] color = {
            "#E6194B", "#b49c3c", "#3c32a6", "#156416", "#b43c90"
        };

        Scanner input = new Scanner(System.in);
        while(true) {
            System.out.println("\n=====MAP COLORING=====\n");
            System.out.println("1. Planar Graph ");
            System.out.println("2. Non-Planar Graph");
            System.out.println("3. Map Coloring Demo");
            System.out.println("4. Exit");
            int userChoice = input.nextInt();
            switch(userChoice) {
                case 1:
                    System.out.println("Planar Graph: Butterfly Graph\n Can be drawn without edges crossing.");
                    MapColorDisplay(planarGraph, color);
                    break;
                case 2:
                    System.out.println("Non-Planar Graph: Connect Five Graph\n Cannot be drawn without edges crossing.");
                    MapColorDisplay(nonPlanarGraph, color);
                    break;
                case 3:
                    System.out.println("Map Coloring Demo: Demo Graph\n Adjacent states cannot share a color.");
                    MapColorDisplay(statesGraph, color);
                    break;
                case 4:
                    System.exit(0);
                default:
                    System.out.println("Invalid selection.");
            
            }
        }
        // Make list os something to display
        // make interface to select each one
    }
}

//java -cp lib/* -ea src/assignments/graphs/MapColoring.java