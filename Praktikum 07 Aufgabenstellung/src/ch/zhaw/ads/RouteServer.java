package ch.zhaw.ads;

import java.util.*;

public class RouteServer implements CommandExecutor {
    /**
    build the graph given a text file with the topology
    */
    public Graph<DijkstraNode, Edge> createGraph(String topo) throws Exception {
        Graph<DijkstraNode,Edge> graph = new AdjListGraph<DijkstraNode, Edge> (DijkstraNode.class,Edge.class);
        for(String line : topo.split("\n")){
            String from = line.split(" ")[0];
            String to = line.split(" ")[1];
            int disance = Integer.parseInt(line.split(" ")[2]);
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


    /**
    apply the dijkstra algorithm
    */
    public void dijkstraRoute(Graph<DijkstraNode, Edge> graph, String from, String to) {
        DijkstraNode startNode = graph.findNode(from);
        DijkstraNode endNode = graph.findNode(to);
        for (DijkstraNode node : graph.getNodes()) {
            node.setMark(false);
            node.setDist(Integer.MAX_VALUE);
            node.setPrev(null);
        }
        Queue<DijkstraNode> redNodes = new PriorityQueue<>();
        startNode.setDist(0);
        redNodes.add(startNode);
        while (!redNodes.isEmpty()) {
            DijkstraNode current = redNodes.remove();
            if (current.equals(to)) return;
            current.setMark(true);
            for (Edge edge : current.getEdges()){
                DijkstraNode neighbour = (DijkstraNode) edge.getDest();
                if (!neighbour.getMark()){
                    double dist = current.getDist() + edge.getWeight();
                    if(dist < neighbour.getDist()) {
                        neighbour.setDist(dist);
                        neighbour.setPrev(current);
                        redNodes.remove(neighbour);
                        redNodes.add(neighbour);
                    }
                }

            }
        }

    }

    /**
    find the route in the graph after applied dijkstra
    the route should be returned with the start town first
    */
    public List<DijkstraNode> getRoute(Graph<DijkstraNode, Edge> graph, String to) {
        List<DijkstraNode> route = new LinkedList<>();
        DijkstraNode town = graph.findNode(to);
        do {
            route.add(0, town);
            town = town.getPrev();
        } while (town != null);
        return route;
    }

    public String execute(String topo) throws Exception {
        Graph<DijkstraNode, Edge> graph = createGraph(topo);
        dijkstraRoute(graph, "Winterthur", "Lugano");
        List<DijkstraNode> route = getRoute(graph, "Lugano");
        // generate result string
        StringBuilder builder = new StringBuilder();
        for (DijkstraNode rt : route) builder.append(rt).append("\n");
        return builder.toString();
    }

    public static void main(String[] args)throws Exception {
        String swiss = "Winterthur Zürich 25\n" +
                    "Zürich Bern 126\n" +
                    "Zürich Genf 277\n" +
                    "Zürich Luzern 54\n" +
                    "Zürich Chur 121\n" +
                    "Zürich Berikon 16\n" +
                    "Bern Genf 155\n" +
                    "Genf Lugano 363\n" +
                    "Lugano Luzern 206\n" +
                    "Lugano Chur 152\n" +
                    "Chur Luzern 146\n" +
                    "Luzern Bern 97\n" +
                    "Bern Berikon 102\n" +
                    "Luzern Berikon 41\n";
        RouteServer server = new RouteServer();
        System.out.println(server.execute(swiss));
    }
}
