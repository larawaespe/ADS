package ch.zhaw.ads;

public class LabyrinthServer implements CommandExecutor {
    ServerGraphics g = new ServerGraphics();

    public Graph<DijkstraNode, Edge> createGraph(String s) {
        // TODO implement 8.2
        Graph<DijkstraNode,Edge> graph = new AdjListGraph<> (DijkstraNode.class,Edge.class);
        for(String line : s.split("\n")){
            String from = line.split(" ")[0];
            String to = line.split(" ")[1];
            int disance = 1;
            try {
                graph.addNode(from);
                graph.addNode(to);
                graph.addEdge(from,to,disance);
                graph.addEdge(to,from,disance);
            } catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        return graph;
    }

    public void drawLabyrinth(Graph<DijkstraNode, Edge> graph) {
        // TODO implement 8.3
        g.drawRect(0.0, 0.0, 10.0, 10.0);
        for(DijkstraNode node :graph.getNodes()){
            for(Edge edge : node.getEdges()) {
                g.drawPath(node.name, edge.getDest().name, false);
            }
        }
    }

    private boolean search(DijkstraNode current, DijkstraNode ziel) {
        // TODO implement 8.4
        current.setMark(true);
        if(current.equals(ziel)) return true;
        for(Edge edge: current.getEdges()){
            DijkstraNode adjacent = (DijkstraNode) edge.getDest();
            if(!adjacent.getMark()){
                if(search(adjacent, ziel)) {
                    adjacent.setPrev(current);
                    return true;
                }
            }
        }
        current.setMark(false);
        return false;
    }

    // search and draw result
    public void drawRoute(Graph<DijkstraNode, Edge> graph, String startNode, String zielNode) {
        // TODO implement 8.4
        DijkstraNode current = graph.findNode(zielNode);
        search(graph.findNode(startNode), current);
        while (current.getPrev() != null) {
            g.drawPath(current.name, current.getPrev().getName(), true);
            current = current.getPrev();
        }
    }

    public String execute(String s) {
        Graph<DijkstraNode, Edge> graph;
        graph = createGraph(s);
        drawLabyrinth(graph);
        drawRoute(graph, "0-6", "3-0");
        return g.getTrace();
    }
}
